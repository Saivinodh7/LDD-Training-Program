# Linux Kernel

## Cross compilation

```bash
export ARCH=arm
export CROSS_COMPILE=arm-linux-gnueabihf-
```

Check:

```bash
echo "$ARCH"
echo "$CROSS_COMPILE"
${CROSS_COMPILE}gcc --version
```

## Typical build

```bash
make <board_defconfig>
make -j$(nproc)
```

Kernel output may include:

```text
arch/arm/boot/zImage
arch/arm/boot/dts/<board>.dtb
```

## Kernel configuration

```bash
make menuconfig
make oldconfig
```

If `menuconfig` reports missing ncurses:

```bash
sudo apt install libncurses-dev
```

## Debugging build errors

Check:

```bash
make V=1
```

Verify:

```bash
echo "$ARCH"
echo "$CROSS_COMPILE"
${CROSS_COMPILE}gcc --version
```

The compiler must support the ARM architecture selected by the kernel.
