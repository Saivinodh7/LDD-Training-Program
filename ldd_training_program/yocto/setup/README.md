# Yocto Setup

## Docker approach used during training

The legacy i.MX6ULL BSP required an older host userspace, so a Docker
Ubuntu 20.04 environment was used.

Example pattern:

```bash
docker run -it \
  --user $(id -u):$(id -g) \
  -v $HOME/check:/work/check \
  ubuntu:20.04
```

Inside the container:

```bash
cat /etc/os-release
gcc --version
python3 --version
```

## Important

Do not run BitBake as root.

If the BSP requires older Python behavior, use the BSP-recommended host/container
version instead of modifying random Python packages in the build tree.
