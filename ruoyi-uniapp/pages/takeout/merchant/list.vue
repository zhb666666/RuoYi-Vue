<template>
	<view class="container">
		<view class="merchant-list">
			<view v-for="item in merchantList" :key="item.id" class="merchant-item" @click="goToDetail(item.id)">
				<image :src="item.logo" class="logo"></image>
				<view class="info">
					<view class="name">{{item.name}}</view>
					<view class="rating">评分: {{item.rating}}</view>
					<view class="delivery">配送费: ¥{{item.deliveryFee}}</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				merchantList: []
			}
		},
		onLoad() {
			this.getList();
		},
		methods: {
			getList() {
				this.$request({
					url: '/api/merchant/list',
					method: 'GET'
				}).then(res => {
					this.merchantList = res.rows;
				})
			},
			goToDetail(id) {
				uni.navigateTo({
					url: '/pages/takeout/merchant/detail?id=' + id
				})
			}
		}
	}
</script>

<style lang="scss">
	.merchant-item {
		display: flex;
		padding: 20rpx;
		border-bottom: 1rpx solid #eee;
		.logo {
			width: 120rpx;
			height: 120rpx;
			border-radius: 10rpx;
		}
		.info {
			margin-left: 20rpx;
			.name {
				font-size: 32rpx;
				font-weight: bold;
			}
			.rating, .delivery {
				font-size: 24rpx;
				color: #666;
				margin-top: 10rpx;
			}
		}
	}
</style>
