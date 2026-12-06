#ifndef MINZ_FPS60_POLICY_H
#define MINZ_FPS60_POLICY_H
#include <stdint.h>
#include <stddef.h>
#include <string.h>
#define FPS60_ENGINE_BYTES 2518520u
#define FPS60_ENGINE_FNV UINT64_C(0xc4ad02cb7305819b)
static inline uint64_t fps60_hash(uint64_t h,const unsigned char *p,size_t n) {
    while(n--) h=(h ^ *p++) * UINT64_C(1099511628211);
    return h;
}
static inline int fps60_expected(const void *p) {
    /* movw r0,0x8889; movt r0,0x3d08; bx lr: Android float return 1/30. */
    const unsigned char expected[10]={0x48,0xf6,0x89,0x00,0xc3,0xf6,0x08,0x50,0x70,0x47};
    return p && memcmp(p,expected,sizeof(expected))==0;
}
static inline float fps60_step(void) { return 1.0f/60.0f; }
#endif
