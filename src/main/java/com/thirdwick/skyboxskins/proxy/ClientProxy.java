package com.thirdwick.skyboxskins.proxy;

import com.thirdwick.skyboxskins.client.SkyboxClientHandler;
import com.thirdwick.skyboxskins.client.SkyboxOneConfig;
import com.thirdwick.skyboxskins.client.SkyboxSkinsCommand;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit() {
        FMLCommonHandler.instance().bus().register(new SkyboxClientHandler());
    }

    @Override
    public void init() {
        new SkyboxOneConfig();
        ClientCommandHandler.instance.registerCommand(new SkyboxSkinsCommand());
    }
}
