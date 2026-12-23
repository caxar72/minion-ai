package minionai;

import minionai.mixin.MobAccessor;
import java.util.Comparator;
import java.util.EnumSet;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.scores.ScoreHolder;

public class MinionAI implements ModInitializer {
    @Override
    public void onInitialize() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> {
            if (entity instanceof PathfinderMob mob && mob.getTags().contains("mn")) {
                MobAccessor a = (MobAccessor) mob;
                a.blox$goals().removeAllGoals(g -> true);
                a.blox$targets().removeAllGoals(g -> true);
                mob.setNoAi(false);
                a.blox$goals().addGoal(0, new FloatGoal(mob));
                a.blox$goals().addGoal(1, new MeleeAttackGoal(mob, 1.2, true));
                a.blox$goals().addGoal(2, new Walk(mob));
                a.blox$targets().addGoal(1, new NearestAttackableTargetGoal<>(mob, Monster.class, 10, true, false,
                        (target, world) -> !target.getTags().contains("mn")));
            }
        });
    }

    static class Walk extends Goal {
        private final PathfinderMob mob;
        Walk(PathfinderMob mob) {
            this.mob = mob;
            setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override public boolean canUse() { return true; }

        @Override
        public void tick() {
            if (mob.tickCount % 10 != 0) return;
            var board = mob.level().getScoreboard();
            var objective = board.getObjective("v");
            if (objective == null) return;
            int mode = board.getOrCreatePlayerScore(ScoreHolder.forNameOnly("#mode"), objective).get();
            Entity to = mode == 1 ? mob.level().getNearestPlayer(mob, 64) : nearest(mode == 2 ? "res" : "goal");
            if (to == null || mob.distanceTo(to) < (mode == 1 ? 3 : 1.5)) mob.getNavigation().stop();
            else mob.getNavigation().moveTo(to, 1.2);
        }

        private Entity nearest(String tag) {
            return mob.level().getEntities(mob, mob.getBoundingBox().inflate(40), e -> e.getTags().contains(tag))
                    .stream().min(Comparator.comparingDouble(mob::distanceTo)).orElse(null);
        }
    }
}
