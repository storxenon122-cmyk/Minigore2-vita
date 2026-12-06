#!/usr/bin/env python3
"""Compatibility check: build sources are now single-source checked-in files.

The old generator rewrote source files from duplicate shell heredocs and could
silently restore stale code. This command intentionally does not modify files.
"""
from preflight import check_sources

if __name__ == '__main__':
    check_sources()
    print('No source regeneration is needed; checked-in files are authoritative.')
