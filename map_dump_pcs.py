#!/usr/bin/env python3
"""Compatibility entry point: decode actual per-thread PCs and module bases."""
import sys
from inspect_crash import main

if __name__ == '__main__':
    if len(sys.argv) == 1:
        sys.argv.append('latest.psp2dmp')
    main()
