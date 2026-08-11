# SD to NAND: Kernel and DTB

This procedure documents the training flow used to copy Linux boot artifacts
from SD into NAND while leaving the root filesystem alone.

## Concept

```text
SD
 |
 +-- zImage
 +-- DTB
 |
 v
U-Boot RAM
 |
 +-- NAND write kernel
 +-- NAND write DTB
 |
 v
NAND
 |
 +-- kernel
 +-- dtb
 +-- existing rootfs
```

## Example U-Boot flow

Load kernel from SD:

```text
fatload mmc 0:1 ${loadaddr} zImage
```

Write kernel to the configured NAND kernel area:

```text
nand write ${loadaddr} 0x600000 ${filesize}
```

Load DTB:

```text
fatload mmc 0:1 ${fdt_addr} <board>.dtb
```

Write DTB:

```text
nand write ${fdt_addr} 0x1000000 ${filesize}
```

Boot from NAND:

```text
nand read ${loadaddr} 0x600000 0xA00000
nand read ${fdt_addr} 0x1000000 0x100000
bootz ${loadaddr} - ${fdt_addr}
```

## Important

`nand write` writes to NAND only. It does not replace the rootfs unless the
destination overlaps the rootfs area.

Before writing:

```text
printenv mtdparts
nand info
nand bad
```

For a real deployment, verify NAND erase/block handling and the BSP's NAND
layout. Never use an example offset blindly.
