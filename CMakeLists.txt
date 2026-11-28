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

include("$ENV{VITASDK}/share/vita.cmake" REQUIRED)

add_executable(minigore2 main.c ndk_shim.c bridge.c opensl_audio.c)

# note: --stack/--heap linker flags are not supported by arm-vita-eabi-ld;
# thread stacks come from the Vita pthread/SELF defaults at runtime.
set_target_properties(minigore2 PROPERTIES
    C_STANDARD 11
)

target_include_directories(minigore2 PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
target_compile_options(minigore2 PRIVATE -O2 -g -fno-strict-aliasing -Wall -Werror)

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
vita_create_vpk(minigore2.vpk ${VITA_TARGETID} minigore2.self
    VERSION  ${VITA_VERSION}
    NAME     "Minigore 2: Zombies"
    FILE     ${VPK_FILES}
)
