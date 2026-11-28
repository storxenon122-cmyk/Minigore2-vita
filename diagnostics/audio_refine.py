from pathlib import Path
p=Path('opensl_audio.c');s=p.read_text().replace('int used, callbacks;','int used, callbacks, executing;').replace('static int audio_port = -1;', 'static int audio_port = -1;\nstatic SceUID audio_tid = -1;')
s=s.replace('LOCK(); int active=done[i].p->used; UNLOCK();\n            if (active)', 'LOCK(); int active=done[i].p->used; done[i].p->executing=active; UNLOCK();\n            if (active)').replace('LOCK(); --done[i].p->callbacks; UNLOCK();','LOCK(); done[i].p->executing=0; --done[i].p->callbacks; UNLOCK();')
s=s.replace('LOCK(); Player *p=OWNER(self,object); p->used=0; p->count=0; p->callback=NULL; UNLOCK();','LOCK(); Player *p=OWNER(self,object); p->used=0; p->count=0; p->callback=NULL;\n    while (p->executing && sceKernelGetThreadId()!=audio_tid) { UNLOCK(); sceKernelDelayThread(1000); LOCK(); }\n    UNLOCK();')
s=s.replace('        int result=thread<0', '        audio_tid=thread;\n        int result=thread<0')
s=s.replace('fmt->endianness!=SL_BYTEORDER_LITTLEENDIAN || !fmt->samplesPerSec', 'fmt->endianness!=SL_BYTEORDER_LITTLEENDIAN || fmt->samplesPerSec<8000000 || fmt->samplesPerSec>192000000')
p.write_text(s)
