/* boot03a_sha256.h - minimal self-contained SHA-256 for BOOT-03A reference
 * digests (FIPS 180-4). Pure, allocation-free, no OS dependency, so the whole
 * implementation is host-testable exactly like the rest of the BOOT-03A policy.
 *
 * Usage: sha256_init / sha256_update / sha256_final. Buffers a partial block
 * internally; `data` may be NULL when len is 0. All results are 32 bytes.
 */
#ifndef MINZ_BOOT03A_SHA256_H
#define MINZ_BOOT03A_SHA256_H
#include <stdint.h>
#include <stddef.h>
#include <string.h>

typedef struct {
    uint32_t h[8];
    uint64_t len;                 /* total message bytes processed */
    uint8_t  buf[64];
    size_t   fill;                /* bytes currently in buf */
} Boot03aSha;

static const uint32_t boot03a_sha_k[64] = {
    0x428a2f98u,0x71374491u,0xb5c0fbcfu,0xe9b5dba5u,0x3956c25bu,0x59f111f1u,0x923f82a4u,0xab1c5ed5u,
    0xd807aa98u,0x12835b01u,0x243185beu,0x550c7dc3u,0x72be5d74u,0x80deb1feu,0x9bdc06a7u,0xc19bf174u,
    0xe49b69c1u,0xefbe4786u,0x0fc19dc6u,0x240ca1ccu,0x2de92c6fu,0x4a7484aau,0x5cb0a9dcu,0x76f988dau,
    0x983e5152u,0xa831c66du,0xb00327c8u,0xbf597fc7u,0xc6e00bf3u,0xd5a79147u,0x06ca6351u,0x14292967u,
    0x27b70a85u,0x2e1b2138u,0x4d2c6dfcu,0x53380d13u,0x650a7354u,0x766a0abbu,0x81c2c92eu,0x92722c85u,
    0xa2bfe8a1u,0xa81a664bu,0xc24b8b70u,0xc76c51a3u,0xd192e819u,0xd6990624u,0xf40e3585u,0x106aa070u,
    0x19a4c116u,0x1e376c08u,0x2748774cu,0x34b0bcb5u,0x391c0cb3u,0x4ed8aa4au,0x5b9cca4fu,0x682e6ff3u,
    0x748f82eeu,0x78a5636fu,0x84c87814u,0x8cc70208u,0x90befffau,0xa4506cebu,0xbef9a3f7u,0xc67178f2u
};

static inline uint32_t boot03a_rotr(uint32_t x, unsigned n)
{
    return (x >> n) | (x << (32u - n));
}

static inline void boot03a_sha_init(Boot03aSha *s)
{
    if (!s) return;
    s->h[0]=0x6a09e667u; s->h[1]=0xbb67ae85u; s->h[2]=0x3c6ef372u; s->h[3]=0xa54ff53au;
    s->h[4]=0x510e527fu; s->h[5]=0x9b05688cu; s->h[6]=0x1f83d9abu; s->h[7]=0x5be0cd19u;
    s->len = 0; s->fill = 0; memset(s->buf, 0, sizeof(s->buf));
}

static inline void boot03a_sha_block(Boot03aSha *s, const uint8_t *p)
{
    uint32_t w[64];
    for (int i = 0; i < 16; ++i) {
        w[i] = ((uint32_t)p[4*i] << 24) | ((uint32_t)p[4*i+1] << 16)
             | ((uint32_t)p[4*i+2] << 8) | (uint32_t)p[4*i+3];
    }
    for (int i = 16; i < 64; ++i) {
        uint32_t s0 = boot03a_rotr(w[i-15],7) ^ boot03a_rotr(w[i-15],18) ^ (w[i-15] >> 3);
        uint32_t s1 = boot03a_rotr(w[i-2],17) ^ boot03a_rotr(w[i-2],19) ^ (w[i-2] >> 10);
        w[i] = w[i-16] + s0 + w[i-7] + s1;
    }
    uint32_t a=s->h[0],b=s->h[1],c=s->h[2],d=s->h[3];
    uint32_t e=s->h[4],f=s->h[5],g=s->h[6],h=s->h[7];
    for (int i = 0; i < 64; ++i) {
        uint32_t S1 = boot03a_rotr(e,6) ^ boot03a_rotr(e,11) ^ boot03a_rotr(e,25);
        uint32_t ch = (e & f) ^ ((~e) & g);
        uint32_t t1 = h + S1 + ch + boot03a_sha_k[i] + w[i];
        uint32_t S0 = boot03a_rotr(a,2) ^ boot03a_rotr(a,13) ^ boot03a_rotr(a,22);
        uint32_t mj = (a & b) ^ (a & c) ^ (b & c);
        uint32_t t2 = S0 + mj;
        h=g; g=f; f=e; e=d+t1; d=c; c=b; b=a; a=t1+t2;
    }
    s->h[0]+=a; s->h[1]+=b; s->h[2]+=c; s->h[3]+=d;
    s->h[4]+=e; s->h[5]+=f; s->h[6]+=g; s->h[7]+=h;
}

static inline void boot03a_sha_update(Boot03aSha *s, const void *data, size_t len)
{
    if (!s || !data || !len) return;
    const uint8_t *p = (const uint8_t *)data;
    s->len += (uint64_t)len;
    if (s->fill) {
        size_t need = 64 - s->fill;
        if (len < need) { memcpy(s->buf + s->fill, p, len); s->fill += len; return; }
        memcpy(s->buf + s->fill, p, need);
        boot03a_sha_block(s, s->buf);
        p += need; len -= need; s->fill = 0;
    }
    while (len >= 64) { boot03a_sha_block(s, p); p += 64; len -= 64; }
    if (len) { memcpy(s->buf, p, len); s->fill = len; }
}

/* Writes 32 digest bytes. Resets nothing; use a fresh context for a new digest. */
static inline void boot03a_sha_final(Boot03aSha *s, uint8_t out[32])
{
    if (!s || !out) return;
    uint64_t bits = s->len * 8u;
    uint8_t pad[72];
    size_t padlen;
    pad[0] = 0x80u;
    padlen = (s->fill < 56) ? (56 - s->fill) : (120 - s->fill);
    /* padlen includes the 0x80 byte, so padlen-1 zero bytes follow it */
    memset(pad + 1, 0, padlen - 1);
    boot03a_sha_update(s, pad, padlen);
    uint8_t lenbuf[8];
    for (int i = 0; i < 8; ++i) lenbuf[i] = (uint8_t)(bits >> (56 - 8*i));
    boot03a_sha_update(s, lenbuf, 8);
    for (int i = 0; i < 8; ++i) {
        out[4*i]   = (uint8_t)(s->h[i] >> 24);
        out[4*i+1] = (uint8_t)(s->h[i] >> 16);
        out[4*i+2] = (uint8_t)(s->h[i] >> 8);
        out[4*i+3] = (uint8_t)(s->h[i]);
    }
}

/* One-shot convenience. */
static inline void boot03a_sha256(const void *data, size_t len, uint8_t out[32])
{
    Boot03aSha s;
    boot03a_sha_init(&s);
    boot03a_sha_update(&s, data, len);
    boot03a_sha_final(&s, out);
}

#endif /* MINZ_BOOT03A_SHA256_H */