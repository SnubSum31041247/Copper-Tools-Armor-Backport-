package coppertoolsarmorbackport;

import coppertoolsarmorbackport.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CopperToolsArmorBackportMod implements ModInitializer {
	public static final String MOD_ID = "copper_tools_armor_backport";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.register();
	}
}
