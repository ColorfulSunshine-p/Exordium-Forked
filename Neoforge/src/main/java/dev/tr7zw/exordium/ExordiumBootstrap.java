//? if forge {

// package dev.tr7zw.exordium;
//
// import net.minecraftforge.api.distmarker.Dist;
// import net.minecraftforge.fml.DistExecutor;
// import net.minecraftforge.fml.common.Mod;
// import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
// import dev.tr7zw.transition.loader.ModLoaderUtil;
//
// @Mod("exordium")
// public class ExordiumBootstrap {
//
//    public ExordiumBootstrap(FMLJavaModLoadingContext context) {
//        ModLoaderUtil.setModLoadingContext(context);
//            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
//         new ExordiumModBase().onInitialize();
//        });
//    }
//    public ExordiumBootstrap() {
//        this(FMLJavaModLoadingContext.get());
//    }
//
// }
//? } else if neoforge {
/*
package dev.tr7zw.exordium;

import dev.tr7zw.exordium.update.UpdateChecker;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod("exordium_forked")
public class ExordiumBootstrap {

    public ExordiumBootstrap() {
        //? if < 1.21.9 {
        /^
         if (FMLEnvironment.dist == Dist.CLIENT) {
             ^///? } else {

        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            //? }
            dev.tr7zw.transition.loader.ModLoaderEventUtil
                    .registerClientSetupListener(() -> new ExordiumModBase().onInitialize());
            NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingIn event) -> UpdateChecker.check());
        }
    }

}
*///? }
