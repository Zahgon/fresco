package dk.alexandra.fresco.framework.sce.evaluator;

import dk.alexandra.fresco.framework.sce.resources.ResourcePool;

public enum EvaluationStrategy {

    SEQUENTIAL {

        @Override
        public <ResourcePoolT extends ResourcePool> BatchEvaluationStrategy<ResourcePoolT> getStrategy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    , SEQUENTIAL_BATCHED {

        @Override
        public <ResourcePoolT extends ResourcePool> BatchEvaluationStrategy<ResourcePoolT> getStrategy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ;

    public abstract <ResourcePoolT extends ResourcePool> BatchEvaluationStrategy<ResourcePoolT> getStrategy();
}
