package star.fourthjose.supernova.misc;

import java.util.function.Function;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

public class Collector<S extends HumanoidRenderState, C extends HumanoidModel<S>> {
	private Cache<ModelLayerLocation, C> modelCache = new Cache<ModelLayerLocation, C>();

	public Collector() {
	}

	public C modelCache(ModelLayerLocation key, Function<ModelLayerLocation, C> func) {
		return modelCache.getOrCreate(key, func);
	}

	public int modelCacheSize() {
		return modelCache.size();
	}

}
