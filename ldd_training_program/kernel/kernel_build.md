# Kernel Build Commands

## Clean

```bash
make clean
make mrproper
```

## Configure

```bash
make <defconfig>
```

## Build

```bash
make -j4
```

or:

```bash
make -j$(nproc)
```

## Build only the DTB

```bash
make dtbs
```

## Build a module

```bash
make modules
```

## Install modules to a staging directory

```bash
make modules_install INSTALL_MOD_PATH=<rootfs-staging>
```

## Verbose build

```bash
make V=1
```

## Verify outputs

```bash
ls -lh arch/arm/boot/zImage
find arch/arm/boot/dts -name "*.dtb"
```
