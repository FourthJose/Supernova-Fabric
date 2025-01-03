package star.fourthjose.supernova.elements.extended;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public enum ExtendedLayer {
	HELMET("helmet"),
	CHESTPLATE("chestplate"),
	LEGGINGS("leggings"),
	BOOTS("boots");

	private String id;

	ExtendedLayer(String id) {
		this.id = id;
	}

	public final String getId() {
		return this.id;
	}
}
