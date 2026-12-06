/* Optional PLT-only diagnostics; original functions retain ownership and ABI.
 * Called after nav_install's full-file identity check, before engine threads.
 * No prologue relocation, disk edits or fixed runtime addresses. */
typedef int Boot02Vorbis(void *,char *,int,int,int,int,int *);
typedef unsigned char *Boot02Image(const unsigned char *,int,int *,int *,int *,int);
static Boot02Vorbis *boot02_ov;
static Boot02Image *boot02_image;
static int boot02_ov_read(void *v,char *p,int n,int endian,int word,int sign,int *section) {
    int track=boot01_tracking();uint64_t start=track?timing_now_us():0;
    int r=boot02_ov(v,p,n,endian,word,sign,section);
    if(track)boot02_work_note(0,start,timing_now_us(),r>0?(unsigned)r:0);
    return r;
}
static unsigned char *boot02_stbi(const unsigned char *p,int n,int *x,int *y,int *c,int req) {
    int track=boot01_tracking();uint64_t start=track?timing_now_us():0;
    unsigned char *r=boot02_image(p,n,x,y,c,req);
    if(track)boot02_work_note(1,start,timing_now_us(),n>0?(unsigned)n:0);
    return r;
}
static uintptr_t boot02_bind(so_module *m,const char *name,const unsigned char sig[8],uintptr_t replacement) {
    uintptr_t original=so_symbol(m,name);unsigned patched=0;
    if(!(original&1) || memcmp((void *)(original&~(uintptr_t)1),sig,8)){
        vita_log("[BOOT02] diagnostic skipped: signature %s",name);return 0;
    }
    for(uint32_t i=0;i<m->num_relplt;++i){Elf32_Rel *r=&m->relplt[i];
        const Elf32_Sym *s=&m->dynsym[ELF32_R_SYM(r->r_info)];
        if(ELF32_R_TYPE(r->r_info)==R_ARM_JUMP_SLOT && !strcmp(m->dynstr+s->st_name,name)){
            *(uintptr_t *)(m->load_addr+r->r_offset)=replacement;++patched;
        }
    }
    vita_log("[BOOT02] diagnostic %s slots=%u",name,patched);
    return original;
}
static void boot02_install(so_module *m) {
    const unsigned char ov[]={0xb0,0xb5,0x02,0xaf,0x86,0xb0,0xd7,0xe9};
    const unsigned char image[]={0xb0,0xb5,0x02,0xaf,0xb0,0xb0,0xdf,0xf8};
    boot02_ov=(Boot02Vorbis *)boot02_bind(m,"ov_read",ov,(uintptr_t)boot02_ov_read);
    boot02_image=(Boot02Image *)boot02_bind(m,"stbi_load_from_memory",image,(uintptr_t)boot02_stbi);
}
