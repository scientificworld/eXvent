package org.scientificworld.exvent;

public record Location(double x, double y, double z, float yaw, float pitch) {
    public int getBlockX() {
        return (int)Math.floor(this.x);
    }

    public int getBlockY() {
        return (int)Math.floor(this.y);
    }

    public int getBlockZ() {
        return (int)Math.floor(this.z);
    }

    public boolean hasChangedBlock(Location other) {
        return (this.getBlockX() != other.getBlockX())
            || (this.getBlockY() != other.getBlockY())
            || (this.getBlockZ() != other.getBlockZ());
    }
}