/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.cv.translator;

import ai.djl.modality.Classifications;
import ai.djl.modality.Input;
import ai.djl.modality.Output;
import ai.djl.modality.cv.VisionLanguageInput;
import ai.djl.ndarray.BytesSupplier;
import ai.djl.ndarray.NDList;
import ai.djl.translate.Batchifier;
import ai.djl.translate.NoBatchifyTranslator;
import ai.djl.translate.TranslateException;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;

/**
 * A {@link Translator} that can handle generic zero-shot-image-classification {@link Input} and
 * {@link Output}.
 */
public class ZeroShotImageClassificationServingTranslator implements NoBatchifyTranslator<Input, Output> {

    private Translator<VisionLanguageInput, Classifications> translator;

    /**
     * Constructs a {@code ZeroShotImageClassificationTranslator} instance.
     *
     * @param translator a {@code Translator} processes token classification input
     */
    public ZeroShotImageClassificationServingTranslator(Translator<VisionLanguageInput, Classifications> translator) {
        this.translator = translator;
    }

    @Override
    public void prepare(TranslatorContext ctx) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, Input input) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Output processOutput(TranslatorContext ctx, NDList list) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
