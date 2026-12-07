// ============================================================================
// 2759. 将 JSON 字符串转换为对象 - 方法一：递归下降解析
// 【题目描述】
// 给定一个字符串 str ，返回 JSON 解析后的 parsedStr 。你可以假设 str 是一个有效的 JSON 字符串，因此它只包含字符串、数字、数组、对象、布尔值和 null。str 不会包含不可见字符和转义字符。
//
// 请在不使用内置的 JSON.parse 方法的情况下解决此问题。
//
// 示例 1：
//
// 输入：str = '{"a":2,"b":[1,2,3]}'
// 输出：{"a":2,"b":[1,2,3]}
// 解释：返回由 JSON 字符串表示的对象。
//
// 示例 2：
//
// 输入：str = 'true'
// 输出：true
// 解释：原始类型是有效的 JSON。
//
// 示例 3：
//
// 输入：str = '[1,5,"false",{"a":2}]'
// 输出：[1,5,"false",{"a":2}]
// 解释：返回由 JSON 字符串表示的数组。
//
// 提示：
//
// - str 是一个有效的 JSON 字符串
//
// - 1 <= str.length <= 10^5
//
// 【算法思路】
// 1. 维护全局扫描指针 i，根据当前字符 str[i] 分派到对应的递归下降解析函数：对象（{）、数组（[）、字符串（双引号）、布尔值（t/f）、null（n）或数字。
// 2. 解析对象与数组时循环跳过逗号并递归调用 parseValue()，遇到闭合括号时结束；解析对象属性时使用 Object.defineProperty 避免原型污染。
// 3. 解析字符串时遇到反斜杠则跳过转义符并读取下一字符，直到遇到闭合双引号。
// 【图示推演】
// 例: str = 「{a:2, b:[1,2]}」 (键带引号)
// i=0 ('{') -> parseObject():
//   parseString() -> key=「a」, 跳过 ':', parseValue() -> parseNumber()=2
//   跳过 ',', parseString() -> key=「b」, 跳过 ':', parseArray() -> [1, 2]
// 遇到 '}' 结束，返回 {a: 2, b: [1, 2]}
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符仅被扫描一次；空间复杂度：O(n)，其中 n 为字符串长度。
// ============================================================================

function jsonParse(str: string): any {
    const n = str.length;
    let i = 0;

    const parseTrue = (): boolean => {
        i += 4;
        return true;
    };

    const parseFalse = (): boolean => {
        i += 5;
        return false;
    };

    const parseNull = (): null => {
        i += 4;
        return null;
    };

    const parseNumber = (): number => {
        let s = '';
        // 读取数字字符直到遇到逗号或闭合括号，再转为 Number
        while (i < n) {
            const c = str[i];
            if (c === ',' || c === '}' || c === ']') {
                break;
            }
            s += c;
            i++;
        }
        return Number(s);
    };

    const parseArray = (): any[] => {
        const arr: any[] = [];
        i++;
        while (i < n) {
            const c = str[i];
            if (c === ']') {
                i++;
                break;
            }
            if (c === ',') {
                i++;
                continue;
            }
            // 递归解析数组中的每一个元素值
            const value = parseValue();
            arr.push(value);
        }
        return arr;
    };

    const parseString = (): string => {
        let s = '';
        i++;
        while (i < n) {
            const c = str[i];
            if (c === '"') {
                i++;
                break;
            }
            // 遇到反斜杠转义符时，跳过反斜杠并直接追加下一个字符
            if (c === '\\') {
                i++;
                s += str[i];
            } else {
                s += c;
            }
            i++;
        }
        return s;
    };

    const parseObject = (): any => {
        const obj: any = {};
        i++;
        while (i < n) {
            const c = str[i];
            if (c === '}') {
                i++;
                break;
            }
            if (c === ',') {
                i++;
                continue;
            }
            // 依次解析对象键名、跳过冒号并递归解析对应属性值
            const key = parseString();
            i++;
            const value = parseValue();
            Object.defineProperty(obj, key, {
                value,
                writable: true,
                enumerable: true,
                configurable: true,
            });
        }
        return obj;
    };
    const parseValue = (): any => {
        // 根据当前首字符分派至对应类型的递归下降解析函数
        const c = str[i];
        if (c === '{') {
            return parseObject();
        }
        if (c === '[') {
            return parseArray();
        }
        if (c === '"') {
            return parseString();
        }
        if (c === 't') {
            return parseTrue();
        }
        if (c === 'f') {
            return parseFalse();
        }
        if (c === 'n') {
            return parseNull();
        }
        return parseNumber();
    };
    return parseValue();
}
