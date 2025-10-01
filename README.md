# Cache Simulator

This project is a simple cache simulator implemented in Java as part of the course **Computer Architecture and Operating Systems**.

## Description

The simulator models a small system consisting of:

- **CPU**: Generates memory read/write requests.
- **Cache**: Direct-mapped cache with data store, tag store, and valid bits. Handles cache hits and misses.
- **DRAM**: Main memory that stores the actual data.

### How it works

1. The CPU issues a memory request (read or write) to the cache.
2. The cache checks if the requested address is already stored:
   - **HIT**: Data is available in the cache and returned immediately.
   - **MISS**: The cache fetches the block from DRAM and updates its data store, tag, and valid bits.
3. Write requests follow a **write-through policy**, updating both the cache and DRAM.

This project demonstrates basic cache operations, address mapping, and the interaction between CPU, cache, and main memory.
