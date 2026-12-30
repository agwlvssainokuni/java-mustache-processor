/*
 * Copyright 2026 agwlvssainokuni
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package cherry.mustache.cli;

/**
 * CLIのエントリポイント。業務ロジックは持たず、{@link CliRunner}への配線のみを行う。
 */
public final class Main {

    private Main() {
    }

    /**
     * CLIを実行し、結果に応じた終了コードでプロセスを終了する。
     *
     * @param args コマンドライン引数
     */
    public static void main(String[] args) {
        ExitCode exitCode = new CliRunner().run(args, System.in, System.out, System.err);
        System.exit(exitCode.code());
    }
}
