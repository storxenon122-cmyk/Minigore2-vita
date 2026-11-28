from pathlib import Path
p=Path('test_io_regressions.py');s=p.read_text();s=s.replace("once=section(shim,'int shim_pthread_once'", "thread=section(shim,'#define PTE_STACK_MIN','/* bionic static synchronization')\nonce=section(shim,'int shim_pthread_once'")
s=s.replace('prefix+assets+clock+logs+once+tests','prefix+assets+clock+logs+thread+once+tests')
s=s.replace('static int once_count;', 'static void *thread_worker(void *arg){return arg;}\nstatic int once_count;')
s=s.replace(' pthread_t threads[8];', ''' pthread_t created;void *returned;
 assert(shim_pthread_create(&created,NULL,thread_worker,(void*)123)==0);
 assert(pthread_join(created,&returned)==0 && returned==(void*)123);
 pthread_attr_t small;assert(!pthread_attr_init(&small));assert(!pthread_attr_setstacksize(&small,16384));
 assert(!shim_pthread_create(&created,&small,thread_worker,(void*)456));
 assert(!pthread_join(created,&returned) && returned==(void*)456);
 size_t original_size;assert(!pthread_attr_getstacksize(&small,&original_size) && original_size==16384);
 pthread_attr_destroy(&small);
 pthread_t threads[8];''');p.write_text(s)
