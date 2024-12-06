package net.fourthjose.supernova.data.records;

public record SingleInt(int value) {
	public int get() {
		return value;
	}
}
