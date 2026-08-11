# U-Boot Command Reference

## General

```text
help
version
bdinfo
printenv
```

## Environment

```text
printenv
printenv bootcmd
printenv bootargs
printenv loadaddr
printenv fdt_addr
setenv <name> <value>
saveenv
```

## MMC / SD

```text
mmc list
mmc dev 0
mmc info
mmc rescan
```

FAT listing/loading:

```text
fatls mmc 0:1
fatload mmc 0:1 ${loadaddr} zImage
fatload mmc 0:1 ${fdt_addr} <board>.dtb
```

## NAND

```text
nand info
nand bad
nand read <ram> <nand-offset> <size>
nand write <ram> <nand-offset> <size>
nand erase <nand-offset> <size>
```

Example from the training board:

```text
nand read ${loadaddr} 0x600000 0xA00000
nand read ${fdt_addr} 0x1000000 0x100000
```

## Memory

```text
md
md.l <address>
mw
cp
```

Use `help <command>` to inspect syntax on the exact U-Boot version.

## Boot

```text
bootz <kernel-address> - <fdt-address>
bootm <kernel-address> - <fdt-address>
```

`bootz` is used for a zImage. `bootm` is used for supported uImage/FIT-style
boot artifacts.

## Safety

Never run `nand erase`, `nand write`, or memory-write commands without
checking the destination first.
