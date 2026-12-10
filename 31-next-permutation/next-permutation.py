class Solution:
    def nextPermutation(self, nums: list[int]) -> None:
        n = len(nums)

        # 1. Find the pivot: rightmost i with nums[i] < nums[i+1]
        i = n - 2
        while i >= 0 and nums[i] >= nums[i + 1]:
            i -= 1

        # 2 & 3. If a pivot exists, swap it with the next larger value in the suffix
        if i >= 0:
            j = n - 1
            while nums[j] <= nums[i]:
                j -= 1
            nums[i], nums[j] = nums[j], nums[i]

        # 4. Reverse the suffix (whole array if no pivot)
        left, right = i + 1, n - 1
        while left < right:
            nums[left], nums[right] = nums[right], nums[left]
            left += 1
            right -= 1