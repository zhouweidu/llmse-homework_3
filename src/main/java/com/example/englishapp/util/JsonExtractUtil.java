package com.example.englishapp.util;

import cn.hutool.core.util.StrUtil;

/**
 * JSON字符串提取工具类，用于处理大模型返回的带格式JSON内容
 */
public class JsonExtractUtil {

    /**
     * 从混合字符串中提取纯净的JSON部分
     * 处理包含```json标记、前后空格、换行符等情况
     *
     * @param mixedContent 包含JSON的混合字符串
     * @return 纯净的JSON字符串，如果未找到则返回原字符串
     */
    public static String extractPureJson(String mixedContent) {
        if (StrUtil.isBlank(mixedContent)) {
            return mixedContent;
        }

        // 去除字符串前后的空白字符（包括空格、换行、制表符等）
        String res = mixedContent.trim();

        // 处理包含```json标记的情况（常见于大模型输出）
        String startMarker = "```json";
        String endMarker = "```";

        int startIndex = res.indexOf(startMarker);
        if (startIndex != -1) {
            // 跳过起始标记
            int contentStart = startIndex + startMarker.length();
            // 查找结束标记
            int endIndex = res.indexOf(endMarker, contentStart);
            if (endIndex != -1) {
                // 提取标记之间的内容并再次trim（处理可能的换行和空格）
                return res.substring(contentStart, endIndex).trim();
            }
        }
        if (res.startsWith("[") && !res.endsWith("]")) {
            // 处理数组的情况，直接返回
            res = res + "]";
        }

        // 如果没有标记，则直接返回trim后的内容（可能已是纯JSON）
        return res;
    }
}