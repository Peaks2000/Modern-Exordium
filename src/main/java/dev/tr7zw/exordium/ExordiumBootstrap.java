//? if forge {

// package dev.tr7zw.exordium;
//
// import net.minecraftforge.api.distmarker.Dist;
// import net.minecraftforge.fml.DistExecutor;
// import net.minecraftforge.fml.common.Mod;
// import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
//
// @Mod("exordium")
// public class ExordiumBootstrap {
//
//    public ExordiumBootstrap(FMLJavaModLoadingContext context) {
//            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> { 
//         ExordiumModBase mod = new ExordiumModBase();
//         mod.onInitialize();
//         context.registerExtensionPoint(net.minecraftforge.client.ConfigScreenHandler.ConfigScreenFactory.class,
//                 () -> new net.minecraftforge.client.ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> mod.createConfigScreen(parent)));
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

 import net.neoforged.api.distmarker.Dist;
 import net.neoforged.fml.loading.FMLEnvironment;
 import net.neoforged.fml.common.Mod;

 @Mod("exordium")
 public class ExordiumBootstrap {

    public ExordiumBootstrap(net.neoforged.bus.api.IEventBus bus, net.neoforged.fml.ModContainer container) {
        //? if < 1.21.9 {
        /^
         if (FMLEnvironment.dist == Dist.CLIENT) {
             ^///? } else {

        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            //? }
                ExordiumModBase mod = new ExordiumModBase();
                bus.addListener((net.neoforged.fml.event.lifecycle.FMLClientSetupEvent event) -> mod.onInitialize());
                container.registerExtensionPoint(net.neoforged.neoforge.client.gui.IConfigScreenFactory.class,
                        (owner, parent) -> mod.createConfigScreen(parent));
            }
    }
    
 }
*///? }
