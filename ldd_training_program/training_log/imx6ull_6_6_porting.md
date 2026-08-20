# Task 08 - MYS-6ULX / i.MX6ULL Kernel 5.10 to 6.6 Porting

## Objective

Investigate moving the board support from a Linux 5.10 based environment to
the NXP i.MX Linux 6.6 branch.

## High-level workflow

```text
Existing 5.10 DTS / defconfig
          |
          v
Compare against 6.6 i.MX sources
          |
          v
Port DTS / DTSI changes
          |
          v
Port kernel configuration
          |
          v
Build U-Boot + Kernel + DTB
          |
          v
Boot target
          |
          v
Test peripherals
```

## Kernel source

The training work used the NXP i.MX Linux 6.6 branch conceptually referred to
as:

```text
lf-6.6.y
```

Use the exact branch/revision selected by the BSP/Yocto manifest.

## DTS porting checklist

Compare:

```text
arch/arm/boot/dts/nxp/imx/
```

and identify:

- board DTS
- board DTSI
- SoC include changes
- pinctrl definitions
- UART
- I2C
- SPI
- USDHC/eMMC/SD
- GPMI NAND
- Ethernet
- LEDs/GPIO

Compile the DTB using the kernel build system rather than relying on an
independent DTC invocation unless the include paths and generated headers are
correctly supplied.

## Defconfig lesson

Copying a 5.10 defconfig directly into 6.6 is useful for comparison, but it is
not guaranteed to be valid because Kconfig symbols change between kernel
versions.

Prefer:

```bash
make <appropriate-6.6-defconfig>
make menuconfig
make olddefconfig
```

then merge board-specific options.

## Build failures

If a compiler rejects ARM instructions, first check the cross compiler:

```bash
arm-linux-gnueabihf-gcc --version
```

and compare it with the compiler/toolchain expected by the kernel/BSP.

## Boot validation

After a successful build, validate in this order:

1. U-Boot starts.
2. DRAM is detected correctly.
3. Storage is detected.
4. Kernel image loads.
5. DTB loads.
6. Kernel starts.
7. Root filesystem mounts.
8. UART works.
9. GPIO/LED works.
10. I2C/SPI/SD/NAND/Ethernet are tested as required.

## Important

A successful kernel compile does not prove the board port is correct.
Hardware validation is required.
