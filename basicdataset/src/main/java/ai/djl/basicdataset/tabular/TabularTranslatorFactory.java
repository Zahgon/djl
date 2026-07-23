/*
 * Copyright 2023 Amazon.com, Inc. or its affiliates. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"). You may not use this file except in compliance
 * with the License. A copy of the License is located at
 *
 * http://aws.amazon.com/apache2.0/
 *
 * or in the "license" file accompanying this file. This file is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES
 * OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */
package ai.djl.basicdataset.tabular;

import ai.djl.Model;
import ai.djl.basicdataset.tabular.utils.Feature;
import ai.djl.modality.Classifications;
import ai.djl.ndarray.NDList;
import ai.djl.translate.ExpansionTranslatorFactory;
import ai.djl.translate.PostProcessor;
import ai.djl.translate.PreProcessor;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * A {@link ai.djl.translate.TranslatorFactory} to extend the {@link TabularTranslator}.
 */
public class TabularTranslatorFactory extends ExpansionTranslatorFactory<ListFeatures, TabularResults> {

    @Override
    protected Translator<ListFeatures, TabularResults> buildBaseTranslator(Model model, Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<ListFeatures> getBaseInputType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<TabularResults> getBaseOutputType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Map<Type, Function<PreProcessor<ListFeatures>, PreProcessor<?>>> getPreprocessorExpansions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Map<Type, Function<PostProcessor<TabularResults>, PostProcessor<?>>> getPostprocessorExpansions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class MapPreProcessor implements PreProcessor<MapFeatures> {

        private TabularTranslator preProcessor;

        MapPreProcessor(PreProcessor<ListFeatures> preProcessor) {
            if (!(preProcessor instanceof TabularTranslator)) {
                throw new IllegalArgumentException("The MapPreProcessor for the TabularTranslatorFactory expects a" + " TabularTranslator, but received " + preProcessor.getClass().getName());
            }
            this.preProcessor = (TabularTranslator) preProcessor;
        }

        @Override
        public NDList processInput(TranslatorContext ctx, MapFeatures input) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ClassificationsTabularPostProcessor implements PostProcessor<Classifications> {

        private PostProcessor<TabularResults> postProcessor;

        ClassificationsTabularPostProcessor(PostProcessor<TabularResults> postProcessor) {
            this.postProcessor = postProcessor;
        }

        @Override
        public Classifications processOutput(TranslatorContext ctx, NDList list) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RegressionTabularPostProcessor implements PostProcessor<Float> {

        private PostProcessor<TabularResults> postProcessor;

        RegressionTabularPostProcessor(PostProcessor<TabularResults> postProcessor) {
            this.postProcessor = postProcessor;
        }

        @Override
        public Float processOutput(TranslatorContext ctx, NDList list) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
