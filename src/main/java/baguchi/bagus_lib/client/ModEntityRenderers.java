package baguchi.bagus_lib.client;

import baguchi.bagus_lib.BagusLib;
import baguchi.bagus_lib.client.render.MiniBaguRenderer;
import baguchi.bagus_lib.entity.MiniBagu;
import baguchi.bagus_lib.register.ModEntities;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModEntityRenderers {
    public static final DeferredClientRegister.EntityRenderers ENTITIES_RENDER_REGISTRY = new DeferredClientRegister.EntityRenderers(BagusLib.MODID);

    public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<MiniBagu>> MINI_BAGU = ENTITIES_RENDER_REGISTRY.registerRenderer(ModEntities.MINI_BAGU, MiniBaguRenderer::new);
}
