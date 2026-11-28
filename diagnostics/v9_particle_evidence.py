from pathlib import Path
p=Path('test_rng.py');s=p.read_text().replace(' return 0;\n}', ''' /* Engine PASource rejection loop: x=2*r/2^31-1, accept 0<x*x+y*y<=1. */
 double old_max=2.0*0xffffff/2147483648.0-1.0;
 assert(2.0*old_max*old_max>1.0);
 shim_srand48(123);
 for(int sample=0;sample<10000;++sample){
  int tries=0;double radius;
  do {double x=2.0*shim_lrand48()/2147483648.0-1.0;double y=2.0*shim_lrand48()/2147483648.0-1.0;
   radius=x*x+y*y;assert(++tries<1000);
  } while(radius>1.0 || radius==0.0);
 }
 return 0;
}''');p.write_text(s)
p=Path('PROJECT_STATUS.md');s=p.read_text();s='''## Additional v9 disassembly evidence

PAPI::PASource::Execute multiplies lrand48 by 0x30000000 (float 2^-31),
then forms x=2*u-1 and y=2*v-1. It branches back while x*x+y*y>1 or ==0.
Old output <=0xffffff means x,y<=-0.984375, so x*x+y*y>=1.93798: the
acceptance condition is impossible. This proves an infinite loop when this
particle path runs, consistent with shooting/hit effects. The regression
also checks 10,000 accepted particle samples with the corrected RNG. Actual
hardware confirmation that this was the observed stall is still pending.

'''+s;p.write_text(s)
