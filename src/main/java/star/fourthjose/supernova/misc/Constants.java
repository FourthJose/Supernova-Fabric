package star.fourthjose.supernova.misc;

import com.google.common.collect.ImmutableMap;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public class Constants {
	public class Attributes {
		public static final ImmutableMap<String, Attribute> TO_CHANGE = ImmutableMap.<String, Attribute>builder()
					.put("armor", new RangedAttribute("attribute.name.armor", 0.0, 0.0, 5000.0).setSyncable(true))
					.build();
	}
}
