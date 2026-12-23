package dev.emi.emi;

// Matches the 26.3 Mth.clamp semantics, which tolerate min > max.
// Java's Math.clamp throws IllegalArgumentException in that case.
public final class EmiMath {

	private EmiMath() {
	}

	public static int clamp(int value, int min, int max) {
		return Math.min(Math.max(value, min), max);
	}

	public static long clamp(long value, long min, long max) {
		return Math.min(Math.max(value, min), max);
	}

	public static float clamp(float value, float min, float max) {
		return value < min ? min : Math.min(value, max);
	}

	public static double clamp(double value, double min, double max) {
		return value < min ? min : Math.min(value, max);
	}
}
