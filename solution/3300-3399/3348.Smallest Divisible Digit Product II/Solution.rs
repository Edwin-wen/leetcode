// ============================================================================
// 3348. 最小可整除数位乘积 II - 方法一：质因数分解 + 贪心从右向左构造
// 【题目描述】
// 给你一个字符串 num ，表示一个 正 整数，同时给你一个整数 t 。
//
// 如果一个整数 没有 任何数位是 0 ，那么我们称这个整数是 无零 数字。
//
// 请你返回一个字符串，这个字符串对应的整数是大于等于 num 的 最小无零 整数，且 各数位之积 能被 t 整除。如果不存在这样的数字，请你返回 "-1" 。
//
// 示例 1：
//
// 输入：num = "1234", t = 256
//
// 输出："1488"
//
// 解释：
//
// 大于等于 1234 且能被 256 整除的最小无零整数是 1488 ，它的数位乘积为 256 。
//
// 示例 2：
//
// 输入：num = "12355", t = 50
//
// 输出："12355"
//
// 解释：
//
// 12355 已经是无零且数位乘积能被 50 整除的整数，它的数位乘积为 150 。
//
// 示例 3：
//
// 输入：num = "11111", t = 26
//
// 输出："-1"
//
// 解释：
//
// 不存在大于等于 11111 且数位乘积能被 26 整除的整数。
//
// 提示：
//
// - 2 <= num.length <= 2 * 10^5
//
// - num 只包含 ['0', '9'] 之间的数字。
//
// - num 不包含前导 0 。
//
// - 1 <= t <= 10^14
//
// 【算法思路】
// 数位 1~9 仅含质因子 2, 3, 5, 7；若 t 除尽 2, 3, 5, 7 后仍大于 1，则无解返回 「-1」。
// 将所需质因子 (c2, c3, c5, c7) 贪心打包为最少个数的数位（优先凑 8、9、6、4），按升序排列即为最小字典序后缀；若所需最少位数大于 len(num)，直接返回该数。
// 否则若 num 无 0 且已满足 t 的质因子需求则直接返回 num；再从右向左（且不超过第一个 '0' 的位置）枚举要增大的位置 i 及更大的数字 bigger，计算剩余所需质因子打包后的最少位数，若不超过右侧空位数 space，则在中间补 '1' 并拼上升序后缀即可；若无法在原长度内构造，则长度加 1 并在高位补 '1'。
// 【图示推演】
// 示例：num = 「1234」, t = 256 = 2^8
// 打包 2^8：8*8*4 -> 最少 3 位 「488」 <= 4 位
// 从右向左尝试：i=3(4) 与 i=2(3) 右侧空位不足；i=1(2) 增大为 4(含 2^2)，剩余需 2^6 -> 打包为 「88」(2位 <= space=2)
// 拼接结果：num[0..0]「1」 + 「4」 + 「88」 = 「1488」
// 【复杂度分析】
// 时间复杂度：O(n + log t)，n 为 num 长度，每位最多尝试 9 个更大数字，质因子打包为 O(1)。
// 空间复杂度：O(n)，构造返回字符串所需的空间。
// ============================================================================

impl Solution {
    const DIGIT_PRIME_COUNTS: [[i32; 4]; 10] = [
        [0, 0, 0, 0],
        [0, 0, 0, 0],
        [1, 0, 0, 0],
        [0, 1, 0, 0],
        [2, 0, 0, 0],
        [0, 0, 1, 0],
        [1, 1, 0, 0],
        [0, 0, 0, 1],
        [3, 0, 0, 0],
        [0, 2, 0, 0],
    ];

    pub fn smallest_number(num: String, t: i64) -> String {
        let (required_prime_counts, has_valid_prime_factors) = Self::factorize_target(t);
        // 分解 t 的 2,3,5,7 质因子；若含其他质因子则无解
        if !has_valid_prime_factors {
            return "-1".to_string();
        }
        let required_digit_counts = Self::prime_counts_to_digits(&required_prime_counts);
        if Self::digit_count(&required_digit_counts) > num.len() as i32 {
            let mut result = String::with_capacity(num.len());
            Self::append_digits(&required_digit_counts, &mut result);
            return result;
        }
        let mut prefix_prime_counts = Self::count_primes_in_number(&num);
        let mut first_zero_index = num.find('0');
        if first_zero_index.is_none() {
            first_zero_index = Some(num.len());
            if required_prime_counts
                .iter()
                .zip(prefix_prime_counts.iter())
                .all(|(required, available)| required <= available)
            {
                // 若 num 本身无 0 且质因子已覆盖 t，则直接返回 num
                return num;
            }
        }
        let length = num.len();
        for index in (0..length).rev() {
            let digit = num.as_bytes()[index] - b'0';
            prefix_prime_counts = Self::subtract_counts(
                prefix_prime_counts,
                Self::DIGIT_PRIME_COUNTS[digit as usize],
            );
            let suffix_length = length - 1 - index;
            // 首个 '0' 右侧的位置无法保留前缀中的 '0'，直接跳过
            if index > first_zero_index.unwrap() {
                continue;
            }
            for bigger_digit in digit as i32 + 1..10 {
                let suffix_digit_counts = Self::prime_counts_to_digits(&Self::subtract_counts(
                    Self::subtract_counts(required_prime_counts, prefix_prime_counts),
                    Self::DIGIT_PRIME_COUNTS[bigger_digit as usize],
                ));
                if Self::digit_count(&suffix_digit_counts) <= suffix_length as i32 {
                    let ones_count = suffix_length as i32 - Self::digit_count(&suffix_digit_counts);
                    let mut result = String::with_capacity(length + 1);
                    result.push_str(&num[..index]);
                    result.push((b'0' + bigger_digit as u8) as char);
                    // 剩余空位填充 '1' 后追加升序最小后缀
                    result.extend(std::iter::repeat('1').take(ones_count as usize));
                    Self::append_digits(&suffix_digit_counts, &mut result);
                    return result;
                }
            }
        }
        let extended_digit_counts = Self::prime_counts_to_digits(&required_prime_counts);
        let mut result = String::with_capacity(length + 1);
        result.extend(
            std::iter::repeat('1')
                .take(length + 1 - Self::digit_count(&extended_digit_counts) as usize),
        );
        Self::append_digits(&extended_digit_counts, &mut result);
        result
    }

    fn factorize_target(mut target: i64) -> ([i32; 4], bool) {
        let mut prime_counts = [0; 4];
        for (index, prime) in [2i64, 3, 5, 7].iter().enumerate() {
            while target % prime == 0 {
                target /= prime;
                prime_counts[index] += 1;
            }
        }
        (prime_counts, target == 1)
    }

    fn count_primes_in_number(num: &str) -> [i32; 4] {
        let mut prime_counts = [0; 4];
        for byte in num.bytes() {
            for index in 0..4 {
                prime_counts[index] += Self::DIGIT_PRIME_COUNTS[(byte - b'0') as usize][index];
            }
        }
        prime_counts
    }

    fn prime_counts_to_digits(prime_counts: &[i32; 4]) -> [i32; 10] {
        // 贪心将质因子打包成最少个数的数位（优先凑 8、9、6、4）
        let count_8 = prime_counts[0] / 3;
        let remaining_2 = prime_counts[0] % 3;
        let count_9 = prime_counts[1] / 2;
        let mut count_3 = prime_counts[1] % 2;
        let mut count_4 = remaining_2 / 2;
        let mut count_2 = remaining_2 % 2;
        let mut count_6 = 0;
        if count_2 == 1 && count_3 == 1 {
            count_2 = 0;
            count_3 = 0;
            count_6 = 1;
        }
        if count_3 == 1 && count_4 == 1 {
            count_2 = 1;
            count_6 = 1;
            count_3 = 0;
            count_4 = 0;
        }
        [
            0,
            0,
            count_2,
            count_3,
            count_4,
            prime_counts[2],
            count_6,
            prime_counts[3],
            count_8,
            count_9,
        ]
    }

    fn append_digits(digit_counts: &[i32; 10], result: &mut String) {
        for digit in 2..10 {
            for _ in 0..digit_counts[digit] {
                result.push((b'0' + digit as u8) as char);
            }
        }
    }

    fn digit_count(digit_counts: &[i32; 10]) -> i32 {
        digit_counts.iter().sum()
    }

    fn subtract_counts(mut counts: [i32; 4], subtrahend: [i32; 4]) -> [i32; 4] {
        for index in 0..4 {
            counts[index] = (counts[index] - subtrahend[index]).max(0);
        }
        counts
    }
}
