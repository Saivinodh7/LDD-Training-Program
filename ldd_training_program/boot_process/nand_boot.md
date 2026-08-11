# NAND Boot

## Verify NAND

```text
nand info
nand bad
printenv mtdparts
```

## Training-board environment

Observed kernel read:

```text
nand read ${loadaddr} 0x600000 0xA00000
```

Observed DTB read:

```text
nand read ${fdt_addr} 0x1000000 0x100000
```

Observed boot:

```text
bootz ${loadaddr} - ${fdt_addr}
```

## Why this works

```text
NAND
 |
 +-- kernel @ 0x00600000
 |
 +-- dtb    @ 0x01000000
 |
 +-- rootfs
 |
 v
U-Boot reads kernel + DTB
 |
 v
bootz
 |
 v
Linux
```

Always verify offsets against `mtdparts` and the actual U-Boot environment.
