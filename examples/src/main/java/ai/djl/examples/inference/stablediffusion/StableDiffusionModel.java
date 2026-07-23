/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.examples.inference.stablediffusion;

import ai.djl.Device;
import ai.djl.ModelException;
import ai.djl.inference.Predictor;
import ai.djl.modality.cv.Image;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.repository.zoo.Criteria;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.NoopTranslator;
import ai.djl.translate.TranslateException;
import java.io.IOException;
import java.util.Arrays;

public class StableDiffusionModel {

    private static final int HEIGHT = 512;

    private static final int WIDTH = 512;

    private static final int OFFSET = 1;

    private static final float GUIDANCE_SCALE = 7.5f;

    private static final float STRENGTH = 0.75f;

    private Predictor<Image, NDArray> vaeEncoder;

    private Predictor<NDArray, Image> vaeDecoder;

    private Predictor<String, NDList> textEncoder;

    private Predictor<NDList, NDList> unetExecutor;

    private Device device;

    public StableDiffusionModel(Device device) throws ModelException, IOException {
        this.device = device;
        String type = device.getDeviceType();
        if (!"cpu".equals(type) && !"gpu".equals(type)) {
            throw new UnsupportedOperationException(type + " device not supported!");
        }
        Criteria<NDList, NDList> unetCriteria = Criteria.builder().setTypes(NDList.class, NDList.class).optModelUrls("https://resources.djl.ai/demo/pytorch/stable-diffusion/" + type + "/unet_traced_model.zip").optEngine("PyTorch").optProgress(new ProgressBar()).optTranslator(new NoopTranslator()).optDevice(device).build();
        this.unetExecutor = unetCriteria.loadModel().newPredictor();
        Criteria<NDArray, Image> decoderCriteria = Criteria.builder().setTypes(NDArray.class, Image.class).optModelUrls("https://resources.djl.ai/demo/pytorch/stable-diffusion/" + type + "/vae_decode_model.zip").optEngine("PyTorch").optTranslator(new ImageDecoder()).optProgress(new ProgressBar()).optDevice(device).build();
        this.vaeDecoder = decoderCriteria.loadModel().newPredictor();
        Criteria<String, NDList> criteria = Criteria.builder().setTypes(String.class, NDList.class).optModelUrls("https://resources.djl.ai/demo/pytorch/stable-diffusion/" + type + "/text_encoder.zip").optEngine("PyTorch").optProgress(new ProgressBar()).optTranslator(new TextEncoder()).optDevice(device).build();
        this.textEncoder = criteria.loadModel().newPredictor();
    }

    public Image generateImageFromText(String prompt, int steps) throws ModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Image generateImageFromImage(String prompt, Image image, int steps) throws ModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void loadImageEncoder() throws ModelException, IOException {
        if (vaeEncoder != null) {
            return;
        }
        Criteria<Image, NDArray> criteria = Criteria.builder().setTypes(Image.class, NDArray.class).optModelUrls("https://resources.djl.ai/demo/pytorch/stable-diffusion/" + device.getDeviceType() + "/vae_encode_model.zip").optEngine("PyTorch").optTranslator(new ImageEncoder(HEIGHT, WIDTH)).optProgress(new ProgressBar()).optDevice(device).build();
        vaeEncoder = criteria.loadModel().newPredictor();
    }
}
