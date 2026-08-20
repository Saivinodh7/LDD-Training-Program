# Task 01 - Linux Device Driver Architecture

## Objective

Understand how an application reaches hardware through the Linux kernel and
a device driver.

## Architecture

```text
User Application
      |
      | system calls / device interface
      v
Linux Kernel
      |
      +-------------------+
      |                   |
      v                   v
Device Driver       Kernel Subsystems
      |              GPIO / I2C / SPI /
      |              UART / LED / etc.
      v
Device Tree / ACPI resources
      |
      v
SoC Controller
      |
      v
Physical Hardware
```

## Platform-driver flow

```text
Boot kernel
   |
   v
Device Tree parsed
   |
   v
Platform device created
   |
   v
Driver registered
   |
   v
compatible strings matched
   |
   v
probe()
   |
   +--> get resources
   +--> configure GPIO/pinctrl
   +--> initialize hardware
   +--> register user interface
   |
   v
Device available to user space

Driver unload/device removal
   |
   v
remove()
   |
   v
release resources
```

## Key functions/concepts

- `module_init()` / `module_exit()`
- `platform_driver`
- `probe()` / `remove()`
- `struct of_device_id`
- Device Tree `compatible`
- pinctrl
- GPIO descriptors
- character-device interfaces
- sysfs
- `/dev`
- `dmesg`

## Debugging principle

When `probe()` is not called, do not immediately debug the GPIO code.
First verify:

1. DT node exists.
2. `compatible` exactly matches the driver's `of_match_table`.
3. Node status is enabled.
4. Driver was built/loaded.
5. Kernel log shows the driver registration.
