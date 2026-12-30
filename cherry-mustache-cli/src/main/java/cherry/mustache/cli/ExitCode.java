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
 * CLIプロセスの終了コード。
 */
public enum ExitCode {
    /** 正常終了。 */
    SUCCESS(0),
    /** コマンドライン引数の不正。 */
    ARGUMENT_ERROR(1),
    /** 入力データまたはテンプレートの構文エラー。 */
    PARSE_ERROR(2),
    /** レンダリング中のエラー、または予期しないエラー。 */
    RENDER_ERROR(3),
    /** ファイル等の入出力エラー。 */
    IO_ERROR(4);

    private final int codeValue;

    ExitCode(int codeValue) {
        this.codeValue = codeValue;
    }

    /**
     * プロセスの終了コードとして使う数値を返す。
     *
     * @return 終了コードの数値
     */
    public int code() {
        return codeValue;
    }
}
