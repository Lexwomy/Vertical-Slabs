package lexwomy.verticalslabs.data;

import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;

@FunctionalInterface
public interface ConditionWrapper<T> {
  T withConditions(T output, ResourceCondition... conditions);
}
