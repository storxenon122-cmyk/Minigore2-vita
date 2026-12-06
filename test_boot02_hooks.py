from pathlib import Path
import subprocess,tempfile
R=Path(__file__).resolve().parent
h=(R/'boot02_engine.h').read_text()
prefix=r'''
#include <stdint.h>
#include <string.h>
#include <assert.h>
#include <elf.h>
typedef struct {unsigned num_relplt;Elf32_Rel *relplt;Elf32_Sym *dynsym;char *dynstr;uintptr_t load_addr;} so_module;
static _Alignas(4) unsigned char code[16];
static uintptr_t so_symbol(so_module *m,const char *s){(void)m;(void)s;return (uintptr_t)code|1;}
static void vita_log(const char *fmt,...){(void)fmt;}
static int enabled=1,notes;static uint64_t bytes;
static int boot01_tracking(void){return enabled;}
static uint64_t timing_now_us(void){return 100;}
static void boot02_work_note(unsigned k,uint64_t s,uint64_t e,uint64_t b){(void)k;(void)s;(void)e;++notes;bytes=b;}
'''
tests=r'''
static int ov(void *v,char *p,int n,int e,int w,int sign,int *sec){assert(v==(void*)1 && p==(char*)2 && n==3 && e==4 && w==5 && sign==6 && sec==(int*)7);return 17;}
static unsigned char *image(const unsigned char *p,int n,int *x,int *y,int *c,int r){assert(p==(void*)1 && n==2 && x==(void*)3 && y==(void*)4 && c==(void*)5 && r==6);return (void*)8;}
int main(void){
 uintptr_t slot=42;Elf32_Rel rel={0,ELF32_R_INFO(0,R_ARM_JUMP_SLOT)};Elf32_Sym sym={0};
 so_module m={1,&rel,&sym,"ov_read",(uintptr_t)&slot};
 const unsigned char sig[8]={1,2,3,4,5,6,7,8};
 assert(!boot02_bind(&m,"ov_read",sig,99) && slot==42);
 memcpy(code,sig,8);assert(boot02_bind(&m,"ov_read",sig,99) && slot==99);
 slot=42;rel.r_info=ELF32_R_INFO(0,R_ARM_ABS32);boot02_bind(&m,"ov_read",sig,99);assert(slot==42);
 (void)boot02_install;
 boot02_ov=ov;boot02_image=image;
 assert(boot02_ov_read((void*)1,(char*)2,3,4,5,6,(int*)7)==17 && notes==1 && bytes==17);
 assert(boot02_stbi((void*)1,2,(void*)3,(void*)4,(void*)5,6)==(void*)8 && notes==2);
 enabled=0;assert(boot02_ov_read((void*)1,(char*)2,3,4,5,6,(int*)7)==17 && notes==2);
}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'test.c').write_text(prefix+h+tests)
 subprocess.run(['cc','-std=gnu11','-Wall','-Wextra','-Werror','-fsanitize=address,undefined','-I',str(R),str(p/'test.c'),'-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],check=True)
print('BOOT02 PLT guard/fallback and decoder ABI forwarding tests passed')
