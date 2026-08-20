# Recent Linux Device Driver Training Work

This section records the practical Linux Device Driver / Embedded Linux work
completed during the recent training sessions.

## Work covered

| Task | Main topics | Result |
|---|---|---|
| Linux Driver Architecture | Kernel, user space, Device Tree, driver model, probe/remove | Architecture understood |
| Hello World Kernel Module | module_init/module_exit, Makefile, insmod/rmmod | Module built and loaded |
| Cross Compilation | ARM kernel tree, ARCH, CROSS_COMPILE, KDIR | Target module built |
| GPIO Platform Driver | platform_driver, of_match_table, probe/remove | Probe executed on target |
| Device Tree GPIO | compatible, pinctrl, GPIO resources | Driver matched DT node |
| LED Control | GPIO initialization, LED ON/OFF, sysfs concepts | LED control path tested |
| Device Tree Debugging | `/proc/device-tree`, dmesg, pin mux | DT node verification |
| i.MX6ULL Build/Boot | kernel, DTB, U-Boot, SD/NAND | Boot/debug workflow practiced |
| Yocto Kernel Module | module recipe, kernel-module package dependency | Recipe/debugging workflow documented |
| Yocto Patch Integration | custom kernel patch in BSP layer | Patch appeared in kernel build |
| MYS-6ULX Porting | 5.10 -> 6.6 DTS/config/build investigation | Porting workflow documented |

## Recommended order

```text
01 Driver architecture
        |
02 Hello World module
        |
03 Cross compile module
        |
04 Device Tree node
        |
05 GPIO platform driver
        |
06 LED test
        |
07 Kernel/DTB integration
        |
08 Yocto recipe
        |
09 Yocto patch integration
        |
10 Full board bring-up
```

## Evidence from target testing

Example driver log sequence observed on the i.MX6ULL target:

```text
gpio_driver: loading out-of-tree module taints kernel.
myled: probe called
myled: GPIO initialized
...
myled: remove called
```

The exact log wording can differ between kernel versions and driver revisions.

## Important rule

The repository documents the training workflow and observed troubleshooting.
Board-specific values such as GPIO numbers, NAND offsets, partition layouts,
kernel versions and U-Boot environment variables must be verified against the
actual board before use.
