# Yocto i.MX6ULL

## Machine configuration

Verify the active machine:

```bash
grep '^MACHINE' conf/local.conf
bitbake -e | grep '^MACHINE='
```

The training environment used:

```text
MACHINE = "myd-y6ull14x14"
```

This is BSP-specific.

## Layers

```bash
bitbake-layers show-layers
```

## Image

```bash
bitbake <image-name>
```

Deployment artifacts normally appear under:

```text
tmp/deploy/images/<machine>/
```

Do not commit `tmp/` to Git.
