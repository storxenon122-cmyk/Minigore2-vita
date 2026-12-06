cmake_minimum_required(VERSION 3.10)

if(NOT DEFINED CMAKE_TOOLCHAIN_FILE)
    if(DEFINED ENV{VITASDK})
        set(CMAKE_TOOLCHAIN_FILE "$ENV{VITASDK}/share/vita.toolchain.cmake"
            CACHE FILEPATH "toolchain file" FORCE)
    else()
        message(FATAL_ERROR "VITASDK not set (export VITASDK=/usr/local/vitasdk)")
    endif()
endif()

project(minigore2 C)

set(VITA_TARGETID "MINZ00001")
set(VITA_VERSION  "01.03")
set(MINIGORE2_BUILD_TAG "fd32-luna-maint01" CACHE STRING "Build tag recorded in the Vita log")
option(MINIGORE2_VERBOSE_DIAGNOSTICS "Enable verbose allocator, asset, constructor, and ABI probe logs" OFF)
option(MINIGORE2_PROFILE_DIAGNOSTICS "Enable low-overhead looper and asset-FD counters" OFF)
set(MINIGORE2_VPK_NAME "minigore2.vpk" CACHE STRING "Output package name inside the selected build directory")
option(MINIGORE2_MSAA_2X "Use 2x MSAA (OFF is an experimental no-MSAA variant)" ON)

option(MINIGORE2_ASTRA_SFX_DIAG "Astra SFX-01 diagnostic: bounded PCM play/clear lifecycle logs (OFF by default)" OFF)

include("$ENV{VITASDK}/share/vita.cmake" REQUIRED)

add_executable(minigore2 main.c ndk_shim.c bridge.c opensl_audio.c
                      third_party/stb/stb_vorbis.c)

# The vendored Ogg Vorbis decoder is third-party: it is expected to be warning
# clean (it is, under -Wall -Wextra), but it is kept out of the project's own
# -Werror flags so an upstream diagnostic can never break our build.
set_source_files_properties(third_party/stb/stb_vorbis.c PROPERTIES
    COMPILE_OPTIONS "-w")

# note: --stack/--heap linker flags are not supported by arm-vita-eabi-ld;
# thread stacks come from the Vita pthread/SELF defaults at runtime.
set_target_properties(minigore2 PROPERTIES
    C_STANDARD 11
)

target_include_directories(minigore2 PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
target_compile_options(minigore2 PRIVATE -O2 -g -fno-strict-aliasing -Wall -Werror)
target_compile_definitions(minigore2 PRIVATE MINIGORE2_BUILD_TAG="${MINIGORE2_BUILD_TAG}")
if(MINIGORE2_VERBOSE_DIAGNOSTICS)
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_VERBOSE_DIAGNOSTICS=1)
else()
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_VERBOSE_DIAGNOSTICS=0)
endif()
if(MINIGORE2_PROFILE_DIAGNOSTICS)
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_PROFILE_DIAGNOSTICS=1)
else()
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_PROFILE_DIAGNOSTICS=0)
endif()
if(MINIGORE2_MSAA_2X)
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_MSAA_2X=1)
else()
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_MSAA_2X=0)
endif()

if(MINIGORE2_ASTRA_SFX_DIAG)
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_ASTRA_SFX_DIAG=1)
else()
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_ASTRA_SFX_DIAG=0)
endif()

target_link_libraries(minigore2
    # order matters for static archives: dependents first, deps after
    vitaGL                  # GLES2 + EGL implementation (C++ -> needs the C++ runtime)
    vitashark               # vitaGL custom shader compiler front-end
    SceGxm_stub             # vitaGL rendering
    SceKernelDmacMgr_stub   # sceDmacMemcpy used by vitaGL
    SceShaccCg_stub         # GLSL -> Cg compiler entry points (needed by vitashark)
    SceShaccCgExt           # sceShaccCgExtEnableExtensions (needed by vitashark)
    taihen_stub_weak        # weak tai* imports used by SceShaccCgExt
                              # (weak so the VPK still boots without a plugin loader)
    SceAppMgr_stub          # sceAppMgrGetBudgetInfo + sceSharedFb* (vitaGL)
    SceCommonDialog_stub    # sceCommonDialogUpdate (vitaGL swap path)
    SceDisplay_stub
    SceAudio_stub
    SceCtrl_stub
    SceTouch_stub
    SceLibKernel_stub       # sceKernel*/sceIo*/sceClibPrintf in this headers revision
    SceKernelThreadMgr_stub # sceKernelDelayThread
    SceSysmem_stub          # sceKernelAllocMemBlock (used by so_util + vitaGL)
    SceSysmodule_stub       # sceSysmoduleLoadModule() - shacccg module
    SceIofilemgr_stub       # sceIo* for engine + asset file access
    mathneon                # matmul4_neon / NEON helpers used by vitaGL
    so_util                 # Android .so loader (Rinnegatamante/so_util)
    stdc++                  # C++ runtime for vitaGL
    supc++                  # __cxa_* / operator new / delete
    kubridge_stub           # ku* - so_util is built with USE_KUBRIDGE
    m
    pthread
    # OpenSL PCM interfaces are implemented in opensl_audio.c.
)

# signature: vita_create_self(target source [opts])
#   target = basename of the generated .self, source = executable target
vita_create_self(minigore2.self minigore2 UNSAFE)

# extra files packed into the vpk, as (local-path dest-in-vpk) pairs
set(VPK_FILES)

# The Cg shader compiler module (libshacccg.suprx) is not part of the VitaSDK
# packages, so it comes from the project dir (fetched from the Vita over FTP)
# or from the toolchain if it happens to be installed there.
set(SHACCCG_SRC "")
if(EXISTS "${CMAKE_CURRENT_SOURCE_DIR}/libshacccg.suprx")
    set(SHACCCG_SRC "${CMAKE_CURRENT_SOURCE_DIR}/libshacccg.suprx")
elseif(EXISTS "${VITASDK}/arm-vita-eabi/lib/libshacccg.suprx")
    set(SHACCCG_SRC "${VITASDK}/arm-vita-eabi/lib/libshacccg.suprx")
endif()
if(SHACCCG_SRC)
    list(APPEND VPK_FILES "${SHACCCG_SRC}" libshacccg.suprx)   # -> app0:/libshacccg.suprx
else()
    message(WARNING "libshacccg.suprx not found: GLSL shaders will not compile at runtime")
endif()
if(EXISTS "${CMAKE_CURRENT_SOURCE_DIR}/sce_sys")
    list(APPEND VPK_FILES sce_sys sce_sys)     # optional LiveArea assets
endif()

# signature: vita_create_vpk(target titleid eboot [opts])
#   eboot (the .self above) is packed automatically as eboot.bin
vita_create_vpk(${MINIGORE2_VPK_NAME} ${VITA_TARGETID} minigore2.self
    VERSION  ${VITA_VERSION}
    NAME     "Minigore 2: Zombies"
    FILE     ${VPK_FILES}
)

option(MINIGORE2_EXPERIMENTAL_60FPS "Guarded experimental 60Hz menu/game timestep" OFF)
if(MINIGORE2_EXPERIMENTAL_60FPS)
    target_compile_definitions(minigore2 PRIVATE MINIGORE2_EXPERIMENTAL_60FPS=1)
endif()
