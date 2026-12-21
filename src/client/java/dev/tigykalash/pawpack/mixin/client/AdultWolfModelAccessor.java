package dev.tigykalash.pawpack.mixin.client;

import net.minecraft.client.model.animal.wolf.AdultWolfModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AdultWolfModel.class)
public interface AdultWolfModelAccessor {
    @Accessor("upperBody")
    ModelPart pawpack$getUpperBody();
}
