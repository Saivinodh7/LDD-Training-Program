# U-Boot Environment

## Useful variables

```text
printenv bootcmd
printenv bootargs
printenv loadaddr
printenv fdt_addr
printenv tee
printenv mtdparts
```

## Training-board bootcmd

Observed:

```text
nand read ${loadaddr} 0x600000 0xA00000;
nand read ${fdt_addr} 0x1000000 0x100000;
if test ${tee} = yes;
then nand read ${tee_addr} 0x6000000 0x400000;
     bootm ${tee_addr} - ${fdt_addr};
else
     bootz ${loadaddr} - ${fdt_addr};
fi
```

## Boot arguments

Observed:

```text
console=ttymxc0,115200
ubi.mtd=rootfs
root=ubi0:rootfs
rootfstype=ubifs
```

Document any customized environment changes here.
