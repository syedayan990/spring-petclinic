/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.samples.petclinic.system;

/**
 * Demo configuration for the CodeSentinel AI secret-masking test.
 *
 * <p>
 * SYNTHETIC CANARY VALUES ONLY. None of them is a real or working credential, and none
 * of them follows a real provider's token format.
 */
public final class DemoSecrets {

	static final String OPENAI_API_KEY = "sk-proj-CANARY0000fake0000not0000real0000";

	static final String DB_URL = "jdbc:postgresql://petclinic:CanaryPass1234@localhost:5432/petclinic";

	static final String API_TOKEN = "canary0token0not0a0real0secret00";

	private DemoSecrets() {
	}

}
