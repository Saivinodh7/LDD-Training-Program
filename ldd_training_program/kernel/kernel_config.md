# Kernel Configuration

## Configuration workflow

```bash
make <board_defconfig>
make menuconfig
make savedefconfig
```

Check the final configuration:

```bash
grep CONFIG_GPIOLIB .config
grep CONFIG_MODULES .config
grep CONFIG_MTD .config
grep CONFIG_MTD_NAND .config
```

For an LED driver, configuration depends on the driver implementation and
kernel GPIO/LED subsystem used. Do not enable unrelated options blindly.

## Missing firmware

If the kernel reports:

```text
No rule to make target .../sdma/sdma-imx6q.bin
```

first determine which selected configuration or driver requests the firmware:

```bash
grep -R "sdma-imx6q.bin" -n . 2>/dev/null
grep SDMA .config
```

Then decide whether the feature is required by the target. Do not disable a
feature merely to hide a build error without checking its dependency.
