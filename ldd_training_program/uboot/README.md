# U-Boot

## First commands after entering U-Boot

```text
version
bdinfo
printenv
```

## Storage

```text
mmc list
mmc info
nand info
nand bad
```

## Environment

```text
printenv bootcmd
printenv bootargs
printenv loadaddr
printenv fdt_addr
printenv mtdparts
```

## Kernel boot

```text
bootz ${loadaddr} - ${fdt_addr}
bootm ${loadaddr} - ${fdt_addr}
```

## Training goal

Learn what U-Boot does before Linux starts:

```text
U-Boot
 |
 +-- initializes board
 +-- initializes DRAM
 +-- initializes storage
 +-- loads kernel
 +-- loads DTB
 +-- supplies bootargs
 +-- jumps to kernel
```
