/* stb_vorbis.h - decls for the vendored Ogg Vorbis decoder.
 *
 * Hand-written to contain ONLY what the Minigore 2 audio backend uses.
 * The struct definitions and prototypes are copied verbatim from the
 * vendored implementation, third_party/stb/stb_vorbis.c, so the two cannot
 * disagree. When the implementation is replaced, re-check this file.
 *
 * Upstream: Ogg Vorbis audio decoder - v1.25 - public domain
 * (dual-licensed MIT or public domain; see the licence block at the end of
 *  stb_vorbis.c). Original version written by Sean Barrett in 2007.
 */
#ifndef MINIGORE2_STB_VORBIS_H
#define MINIGORE2_STB_VORBIS_H

#include <stddef.h>

#ifdef __cplusplus
extern "C" {
#endif

/* ---- types, copied verbatim from upstream ----------------------------- */
typedef struct stb_vorbis stb_vorbis;

typedef struct
{
   char *alloc_buffer;
   int   alloc_buffer_length_in_bytes;
} stb_vorbis_alloc;

typedef struct
{
   unsigned int sample_rate;
   int channels;

   unsigned int setup_memory_required;
   unsigned int setup_temp_memory_required;
   unsigned int temp_memory_required;

   int max_frame_size;
} stb_vorbis_info;

/* ---- error codes, copied verbatim from upstream ----------------------- */
enum STBVorbisError
{
   VORBIS__no_error=0,
   VORBIS_need_more_data=1,             // not a real error
   VORBIS_invalid_api_mixing=2,         // can't mix API modes
   VORBIS_outofmem=3,                   // not enough memory
   VORBIS_feature_not_supported=4,      // uses floor 0
   VORBIS_too_many_channels=5,          // STB_VORBIS_MAX_CHANNELS is too small
   VORBIS_file_open_failure=6,          // fopen() failed
   VORBIS_seek_without_length=7,        // can't seek in unknown-length file
   VORBIS_unexpected_eof=10,            // file is truncated?
   VORBIS_seek_invalid=11,              // seek past EOF
   VORBIS_out_of_data=12,               // not a real error: ran out of data
};

/* ---- prototypes used by opensl_audio.c -------------------------------- */
extern stb_vorbis *stb_vorbis_open_pushdata(
         const unsigned char *datablock, int datablock_length_in_bytes,
         int *datablock_memory_consumed_in_bytes,
         int *error,
         const stb_vorbis_alloc *alloc_buffer);

extern int stb_vorbis_decode_frame_pushdata(
         stb_vorbis *f,
         const unsigned char *datablock, int datablock_length_in_bytes,
         int *channels,             /* place to write number of float * buffers */
         float ***output,           /* place to write float ** array of float * buffers */
         int *samples               /* place to write number of output samples */
     );

extern void stb_vorbis_flush_pushdata(stb_vorbis *f);
extern void stb_vorbis_close(stb_vorbis *f);
extern int  stb_vorbis_get_error(stb_vorbis *f);
extern stb_vorbis_info stb_vorbis_get_info(stb_vorbis *f);
extern int  stb_vorbis_seek_start(stb_vorbis *f);
extern float stb_vorbis_stream_length_in_seconds(stb_vorbis *f);

#ifdef __cplusplus
}
#endif

#endif /* MINIGORE2_STB_VORBIS_H */