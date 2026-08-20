# LDD Training Program

Hands-on Embedded Linux and Linux Device Driver training based on practical work
with the NXP i.MX6ULL / MYS-6ULX platform.

This repository follows a simple learning structure:

```text
Boot Process
     |
     +--> U-Boot
     |      |
     |      +--> Board Init
     |      +--> Environment
     |      +--> NAND / MMC
     |
     +--> Linux Kernel
     |      |
     |      +--> Kernel Config
     |      +--> Cross Compilation
     |
     +--> Device Tree
     |      |
     |      +--> Nodes / Properties
     |      +--> Pin Mux
     |      +--> GPIO
     |
     +--> Linux Device Drivers
     |      |
     |      +--> Kernel Module
     |      +--> Character Driver
     |      +--> LED Driver
     |
     +--> Root Filesystem
     |
     +--> User Space
     |
     +--> Yocto / BitBake
            |
            +--> U-Boot
            +--> Kernel
            +--> DTB
            +--> RootFS
```

## Main platform

- NXP i.MX6ULL
- MYS-6ULX / Viyara MX6ULL IoT board
- ARM Linux
- U-Boot
- Linux Kernel
- Device Tree
- Yocto / BitBake

## Repository map

| Directory | Purpose |
|---|---|
| `boot_process/` | ROM -> U-Boot -> Kernel -> DTB -> RootFS |
| `uboot/` | U-Boot commands, board init, environment |
| `kernel/` | Kernel build, configuration, cross compilation |
| `device_tree/` | DTS syntax, pin mux, GPIO, i.MX6ULL |
| `device_drivers/` | Kernel modules, character driver, LED driver |
| `yocto/` | Poky, BitBake, recipes, i.MX6ULL image build |
| `imx6ull_mys6ulx/` | Board-specific notes and commands |
| `linux_system_programming/` | Linux process-management fundamentals |
| `docs/` | General architecture and troubleshooting |

## Practical learning path

1. Understand SoC / SoM / SBC / MCU / MPU concepts.
2. Understand the boot flow.
3. Build U-Boot and understand board initialization.
4. Boot Linux from SD.
5. Understand kernel + DTB + rootfs.
6. Program kernel and DTB into NAND.
7. Learn Device Tree nodes and pin multiplexing.
8. Configure an i.MX6ULL LED GPIO.
9. Build a Linux LED driver.
10. Cross compile and test a kernel module.
11. Build the system with Yocto / BitBake.
12. Add custom applications and recipes.

## Important board boot information

The training board was observed with:

```text
CPU:        i.MX6ULL rev1.1
DRAM:       256 MiB
NAND:       256 MiB
U-Boot:     2020.04
Board:      VIYARA MX6ULL IOT Board
```

One observed U-Boot environment used:

```text
bootargs=console=ttymxc0,115200 ubi.mtd=rootfs root=ubi0:rootfs rootfstype=ubifs
mtdparts=gpmi-nand:5m(boot),1m(env),10m(kernel),1m(dtb),-(rootfs)
```

And:

```text
bootcmd=nand read ${loadaddr} 0x600000 0xA00000;
         nand read ${fdt_addr} 0x1000000 0x100000;
         if test ${tee} = yes;
         then nand read ${tee_addr} 0x6000000 0x400000;
              bootm ${tee_addr} - ${fdt_addr};
         else bootz ${loadaddr} - ${fdt_addr};
         fi
```

Treat these addresses as the values from the training board, not universal
i.MX6ULL values. Always check `printenv`, `mtdparts`, `nand info`, and the BSP.

## Do not commit generated output

```text
build/
tmp/
sstate-cache/
downloads/
*.o
*.ko
*.dtb
zImage
Image
*.imx
rootfs.tar.*
```

Commit source, patches, configuration fragments, recipes, scripts, and
documentation.

## Goal

Understand the complete relationship:

```text
Hardware
   |
   v
i.MX6ULL
   |
   v
Boot ROM
   |
   v
U-Boot
   |
   +--> Board Init
   +--> Environment
   +--> Kernel
   +--> DTB
   |
   v
Linux Kernel
   |
   +--> Device Tree
   |      |
   |      +--> Pin Mux
   |      +--> GPIO
   |
   +--> Device Driver
   |      |
   |      +--> led.c
   |
   v
RootFS
   |
   v
User Space Application
```

---

# Recent Practical Training Additions

The repository now includes a `training_log/` section documenting the recent
hands-on work in Linux Device Drivers, i.MX6ULL board bring-up and Yocto.

### Added practical topics

- Linux Device Driver architecture and platform-driver flow
- Hello World kernel module
- ARM cross-compilation of an external module
- Device Tree `compatible` matching
- GPIO platform-driver `probe()` / `remove()`
- i.MX6ULL pin mux and GPIO debugging
- LED ON/OFF validation workflow
- Kernel module `ELF` / vermagic troubleshooting
- Yocto external kernel-module recipe
- Yocto package dependency troubleshooting
- Kernel patch integration through a BSP layer
- Yocto layer compatibility and machine selection
- i.MX6ULL Linux 5.10 -> 6.6 porting workflow
- UART, I2C, SPI, GPIO, MMC and NAND validation

## New source examples

```text
device_drivers/
├── kernel_module/
│   ├── hello_driver.c
│   └── Makefile
└── led_driver/
    ├── gpio_platform_driver.c
    ├── Makefile
    └── device_tree/
        └── myled-example.dts
```

These are training examples. Board-specific GPIO numbers, pin mux values and
Device Tree properties must be verified against the actual schematic and BSP.

## Recent training documentation

```text
training_log/
├── README.md
├── linux_device_driver_architecture.md
├── hello_world_kernel_module.md
├── gpio_platform_driver.md
├── device_tree_pinmux_debug.md
├── kernel_module_troubleshooting.md
├── yocto_kernel_module_and_patch.md
├── yocto_build_troubleshooting.md
├── imx6ull_6_6_porting.md
└── peripheral_validation.md
```

## Training philosophy

First make the driver work outside Yocto:

```text
Source
  -> cross compile
  -> insmod
  -> dmesg
  -> functional test
```

Then integrate it into Yocto:

```text
Recipe
  -> BitBake
  -> package
  -> image
  -> boot
  -> functional test
```

This makes it easier to identify whether a problem belongs to the driver,
kernel, Device Tree, toolchain, BitBake recipe or image configuration.

## Push this repository to GitHub

After reviewing the generated files:

```bash
cd ldd_training_program

git status
git diff
git add .
git commit -m "Add recent Linux device driver training tasks"
git push origin main
```

The generated archive contains the existing repository content plus the new
training files. Existing files were not intentionally deleted or overwritten
except for the two documentation files that were explicitly extended:
`README.md` and `yocto/recipes/kernel_module/README.md`.
