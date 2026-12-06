/* Reversible experiment: engine allocMemory uses alignment16. Larger requests
 * and other alignments retain the historical cushion. No allocation ABI needs
 * 4096 extra bytes; residual engine overruns still require hardware validation. */
#ifndef MEM02_SMALL_SLACK
#define MEM02_SMALL_SLACK 256u
#endif
static size_t mem02_slack(size_t alignment,size_t requested) {
    return alignment==16 && requested<=256 ? MEM02_SMALL_SLACK : 4096u;
}
