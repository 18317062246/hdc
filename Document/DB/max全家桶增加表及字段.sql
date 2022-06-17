--新增街道表
CREATE TABLE [dbo].[GEO_Street](
	[StreetID] [int] IDENTITY(1,1) NOT NULL,
	[StreetCode] [nvarchar] (20) NOT NULL,
	[CityID] [int] NOT NULL,
	[DistrictID] [int] NOT NULL,
	[StreetName] [nvarchar] (200) NOT NULL,
	[StreetNameFullPY] [nvarchar](300) NOT NULL,
	[Sequence] [int] NULL DEFAULT ((0)),
	[Longitudes] [float] NULL,
	[Latitudes] [float] NULL,
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateUserNo] [varchar](50) NULL,
	[CreateUserName] [nvarchar](50) NULL,ORM_Building_Street
    [CreateTime] [datetime] NULL,
	[UpdateUserNo] [varchar](50) NULL,
	[UpdateUserName] [nvarchar](50) NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_GEO_Street] PRIMARY KEY CLUSTERED 
(
	[StreetID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

-- 新增楼盘栋座和街道关系表
CREATE TABLE [dbo].[ORM_Building_Street](
	[ID] [int] IDENTITY(1,1) NOT NULL,
	[EstateID] [int] NOT NULL,
	[BuildingID] [bigint] NOT NULL,
	[StreetID] [int] NOT NULL,
	[StreetNoFrom] [nvarchar](50) NOT NULL,
	[StreetNoTo] [nvarchar](50) NOT NULL,
	[StreetNoNumFrom] [int] NOT NULL,
	[StreetNoNumTo] [int] NOT NULL,
	[StreetNoIsOddOrEvenNum] [int]  NULL,
	[IsPrimary] [bit] NULL DEFAULT ((0)),
	[Sequence] [int] NULL DEFAULT ((0)),
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateTime] [datetime] NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_ORM_Building_Street] PRIMARY KEY CLUSTERED 
(
	[ID] ASC,
	[BuildingID] ASC,
	[StreetID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号从' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoFrom'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号到' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoTo'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号（数字）从' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoNumFrom'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号（数字）到' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoNumTo'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号奇偶' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoIsOddOrEvenNum'
GO

-- 新增栋座楼层表
CREATE TABLE [dbo].[EST_BuildingFloor](
	[FloorID] [int] IDENTITY(1,1) NOT NULL,
	[BuildingID] [bigint] NOT NULL,
	[FloorName] [nvarchar] (20)  NULL,
	[MappingFloorID] [bigint] NOT NULL,
	[PropertyUsage] [int]  NULL,
	[RoomNoRule][int]  NULL,
	[PropertyRightYears] [int]  NULL,
	[ElectricityType]  [nvarchar] (10)  NULL,
	[WaterType]  [nvarchar] (10)  NULL,
	[PropertyManagementFeeDesc] [nvarchar] (50)  NULL,
	[ElevatorNumber] [int]  NULL,
	[ElevatorRoomNumber] [int]  NULL,
	[FloorHight] [decimal](18, 2)  NULL DEFAULT ((0)),
	[FloorArea] decimal(18,2)  NULL DEFAULT ((0)),
	[AirConditioningOpenTime] [nvarchar](100)  NULL,
	[AirFeeDesc] [nvarchar](100)  NULL,
	[FloorDESC] [nvarchar](100)  NULL,
	[IsOnlyRent] [bit] NULL DEFAULT ((0)),
	[NoPublic] [bit] NULL DEFAULT ((0)),
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateUserNo] [varchar](50) NULL,
	[CreateUserName] [nvarchar](50) NULL,
	[CreateTime] [datetime] NULL,
	[UpdateUserNo] [varchar](50) NULL,
	[UpdateUserName] [nvarchar](50) NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_EST_BuildingFloor] PRIMARY KEY CLUSTERED 
(
	[FloorID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'栋座ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'BuildingID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层名称' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorName'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'MappingFloorID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'Est_BuildingFloor', @level2type=N'COLUMN',@level2name=N'MappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'层高' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorHight'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层面积' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorArea'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业用途' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyUsage'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'房号规则' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'RoomNoRule'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'产权年限' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyRightYears'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'用电类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElectricityType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'用水类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'WaterType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业管理费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyManagementFeeDesc'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'梯数' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElevatorNumber'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'梯户数' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElevatorRoomNumber'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调开放时间' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'AirConditioningOpenTime'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'AirFeeDesc'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层描述' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorDESC'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'只租不售' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'IsOnlyRent'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止放盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'NoPublic'
GO


-- 新增楼层字典表
CREATE TABLE [dbo].[EST_MappingFloor](
	[MappingFloorID] [bigint] IDENTITY(1,1) NOT NULL,
	[MappingFloorCode] [varchar](36)  NULL,
	[FloorName] [nvarchar](20) NULL,
	[SearchFloor] [nvarchar](20) NULL,
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateUserNo] [varchar](50) NULL,
	[CreateUserName] [nvarchar](50) NULL,
	[CreateTime] [datetime] NULL,
	[UpdateUserNo] [varchar](50) NULL,
	[UpdateUserName] [nvarchar](50) NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_EST_MappingFloor] PRIMARY KEY CLUSTERED 
(
	[MappingFloorID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层名称' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_MappingFloor', @level2type=N'COLUMN',@level2name=N'FloorName'
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'检索楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_MappingFloor', @level2type=N'COLUMN',@level2name=N'SearchFloor'
GO






--楼盘表附加工商写字楼信息
-- 新增楼层表
CREATE TABLE [dbo].[EST_EstateUplinkInfo](
	[EstateID] [int]  NOT NULL,
	[TotalFloors] [int] NULL,
	[LowestMappingFloorID] [int] NULL,
	[HighestMappingFloorID] [int] NULL,
	[PropertyLevel] [nvarchar](20)  NULL,
	[BusinessFloorAll] [int] NULL,
    [FloorHight] [decimal](18, 2) NULL  DEFAULT ((0)),
	[FloorArea] [decimal](18, 2) NULL  DEFAULT ((0)),
	[AreaNetRate] [decimal](18, 2) NULL  DEFAULT ((0)),
	[Layout] [nvarchar](300)  NULL,
	[WallOut] [nvarchar](300)  NULL,
	[ElevatorBrand] [nvarchar](100)  NULL,
	[AirConditioning] [nvarchar](100)  NULL,
	[AirFeeDesc] [nvarchar](100)  NULL,
	[Network] [nvarchar](100)  NULL,
	[IsRegisterCompany] [bit] NULL DEFAULT ((0)),
	[WellKnownCompany] [ntext] NULL,
	[Communication] [nvarchar](100)  NULL,
	[SecuritySystems] [nvarchar](100)  NULL,
	[AirConditioningType] [int] NULL,
	[AirFeeType] [nvarchar](100)  NULL,
	[AirConditioningOpenTime] [nvarchar](100)  NULL,
 CONSTRAINT [PK_EST_EstateUplinkInfo] PRIMARY KEY CLUSTERED 
(
	[EstateID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'总层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'TotalFloors'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'最低楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'LowestMappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'最高楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'HighestMappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业等级' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'PropertyLevel'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'商业总层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'BusinessFloorAll'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'标准层高' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'FloorHight'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'标准层面积' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'FloorArea'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'实用率' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AreaNetRate'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'大厦布局' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'Layout'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'外墙' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'WallOut'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'电梯品牌' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'ElevatorBrand'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调系统' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioning'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirFeeDesc'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'网络' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'Network'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'可注册公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'IsRegisterCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'知名公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'WellKnownCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'安防系统' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'SecuritySystems'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioningType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调计费方式' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirFeeType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调开放时间' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioningOpenTime'
GO


-- 门店表增加字段
--门店名称全拼
ALTER TABLE [dbo].[BIZ_Store] ADD StoreNameFullPY [nvarchar](100)  NULL


-- 楼盘表增加字段
--销售公司
ALTER TABLE [dbo].[EST_Estate] ADD SaleCompany  [nvarchar](100)  NULL

--管理费（文本）
ALTER TABLE [dbo].[EST_Estate] ADD PropertyManagementFeeDesc [nvarchar](100)  NULL

--楼盘附加信息表增加字段
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD ShoppingDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD BankDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD CateringDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD MetroDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD HotelDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD Infrastructure [nvarchar](max)  NULL



--栋座表增加字段
ALTER TABLE [dbo].[EST_Building] ADD BuildingNameFullPY [varchar](100)  NULL
ALTER TABLE [dbo].[EST_Building] ADD BuildingNameFirstPY [varchar](50) NULL
ALTER TABLE [dbo].[EST_Building] ADD CertNameFirstPY [varchar](50) NULL
ALTER TABLE [dbo].[EST_Building] ADD BuildingArea [int] NULL DEFAULT ((0))
ALTER TABLE [dbo].[EST_Building] ADD PropertyManagementFeeDesc [nvarchar](100)  NULL

--楼盘表附加工商写字楼信息
-- 新增楼层表
CREATE TABLE [dbo].[EST_BuildingUplinkInfo](
	[BuildingID] [bigint]  NOT NULL,
	[LowestMappingFloorID] [int] NULL,
	[HighestMappingFloorID] [int] NULL,
	[PropertyLevel] [nvarchar](20)  NULL,
    [FloorHight] [decimal](18, 2) NULL  DEFAULT ((0)),
	[FloorArea] [decimal](18, 2) NULL  DEFAULT ((0)),
	[AreaNetRate] [decimal](18, 2) NULL  DEFAULT ((0)),
	[Layout] [nvarchar](300)  NULL,
	[WallOut] [nvarchar](300)  NULL,
	[ElevatorBrand] [nvarchar](100)  NULL,
	[AirConditioning] [nvarchar](100)  NULL,
	[AirFeeDesc] [nvarchar](100)  NULL,
	[Network] [nvarchar](100)  NULL,
	[IsRegisterCompany] [bit] NULL DEFAULT ((0)),
	[WellKnownCompany] [ntext] NULL,
	[RegisterAddress] [nvarchar](100)  NULL,
	[ElevatorTotal] [nvarchar](100)  NULL,
	[Parking] [nvarchar](100)  NULL,
	[Developer] [nvarchar](100)  NULL,
	[PropertyCompany] [nvarchar](100)  NULL,
	[Address] [nvarchar](150)  NULL,
	[ParkingFee] [nvarchar](100)  NULL,
	[Infrastructure] [nvarchar](100)  NULL,
	[SupportingFacilities] [nvarchar](400)  NULL,
	[SecuritySystems] [nvarchar](100)  NULL,
	[PropertyCompanyTel] [nvarchar](100)  NULL,
	[SaleCompany] [nvarchar](100)  NULL,
	[SaleTEL] [nvarchar](50)  NULL,
	[AirConditioningType] [int] NULL,
	[AirFeeType] [nvarchar](100)  NULL,
	[AirConditioningOpenTime] [nvarchar](100)  NULL,
	
 CONSTRAINT [PK_EST_BuildingUplinkInfo] PRIMARY KEY CLUSTERED 
(
	[BuildingID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'最低楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'LowestMappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'最高楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'HighestMappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业等级' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'PropertyLevel'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'标准层高' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'FloorHight'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'标准层面积' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'FloorArea'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'实用率' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AreaNetRate'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'大厦布局' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Layout'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'外墙' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'WallOut'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'电梯品牌' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'ElevatorBrand'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调系统' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioning'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirFeeDesc'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'网络' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Network'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'可注册公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'IsRegisterCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'知名公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'WellKnownCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'注册地址' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'RegisterAddress'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'电梯总数量' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'ElevatorTotal'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'停车位' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Parking'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'开发商' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Developer'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'PropertyCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'地址' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Address'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'停车费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'ParkingFee'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'基础设施' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Infrastructure'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'配套设施' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'SupportingFacilities'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'安防系统' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'SecuritySystems'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业电话' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'PropertyCompanyTel'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'销售公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'SaleCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'销售电话' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'SaleTEL'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioningType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调计费方式' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirFeeType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调开放时间' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioningOpenTime'
GO


																																					
--新增楼盘物业用途表（一个楼盘多个物业用途）
CREATE TABLE [dbo].[EST_EstatePropertyUsage](
	[EstateID] [int]  NOT NULL,
	[PropertyUsage] [int]  NOT NULL,
	
 CONSTRAINT [PK_EST_EstatePropertyUsage] PRIMARY KEY CLUSTERED 
(
	[EstateID] ASC,
	[PropertyUsage] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO		

																																					
--新增楼盘物业用途表（一个楼盘多个物业用途）
CREATE TABLE [dbo].[EST_BuildingPropertyUsage](
	[BuildingID] [bigint]  NOT NULL,
	[PropertyUsage] [int]  NOT NULL,
	
 CONSTRAINT [PK_EST_BuildingPropertyUsage] PRIMARY KEY CLUSTERED 
(
	[BuildingID] ASC,
	[PropertyUsage] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO			



-----------2022-02-14 新增


-- 楼盘表增加字段
--父楼盘ID
ALTER TABLE [dbo].[EST_Estate] ADD ParentEstateID  INT  NULL  DEFAULT ((0))  

-- 是否大楼盘
ALTER TABLE [dbo].[EST_Estate] ADD IsBigEstate  BIT NULL DEFAULT ((0))

--燃气类型
ALTER TABLE [dbo].[EST_Estate] ADD GasType  NVARCHAR(10) NULL 


-- 重新创建以下2个表 
[EST_BuildingUplinkInfo]	[EST_EstateUplinkInfo]	

--业务行政区ID
ALTER TABLE [dbo].[EST_Estate] ADD [BusinessDistrictID] INT  NULL  DEFAULT ((0))  


-- 重新创建以下2个表 
[EST_BuildingUplinkInfo]	[EST_EstateUplinkInfo]	

--重新创建楼层表
	
[dbo].[EST_BuildingFloor]


-- 创建A+业务行政区
CREATE TABLE [dbo].[GEO_BusinessDistrict](
	[BusinessDistrictID] [int] IDENTITY(1,1) NOT NULL,
	[CityID] [int] NOT NULL,
	[BusinessDistrictName] [nvarchar](50) NULL,
	[FullPY] [varchar](200) NULL,
	[FirstPY] [varchar](50) NULL,
	[Longitudes] [float] NULL,
	[Latitudes] [float] NULL,
	[Sequence] [int] NULL,
	[IsDelete] [bit] NULL,
	[CreateUserNo] [varchar](50) NULL,
	[CreateUserName] [nvarchar](50) NULL,
	[CreateTime] [datetime] NULL,
	[UpdateUserNo] [varchar](50) NULL,
	[UpdateUserName] [nvarchar](50) NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_GEO_BusinessDistrict] PRIMARY KEY CLUSTERED 
(
	[BusinessDistrictID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

SET ANSI_PADDING OFF
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'排列顺序' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_BusinessDistrict', @level2type=N'COLUMN',@level2name=N'Sequence'
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'业务行政区信息表' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_BusinessDistrict'
GO


-- 学校表增加字段
--学校状态 1有效,0,无效
ALTER TABLE [dbo].[EDU_School] ADD SchoolStatus  BIT NULL DEFAULT ((1))		

--学校户口限制
ALTER TABLE [dbo].[EDU_School] ADD SchoolLimit    [nvarchar](10)			

-- 房间表增加字段
--得房率
ALTER TABLE [dbo].[EST_House] ADD AreaNetRate  [decimal](18, 2) NULL  DEFAULT ((0))
--层高
ALTER TABLE [dbo].[EST_House] ADD FloorHeight [decimal](18, 2) NULL  DEFAULT ((0))
--对应楼层ID
ALTER TABLE [dbo].[EST_House] ADD FloorID  INT  NULL  DEFAULT ((0))


 [dbo].[EST_House] 新增 FloorID
 
 
 
 
 -- 楼盘表增加字段
--小区图锁定
ALTER TABLE [dbo].[EST_Estate] ADD IsEstateImgLock  BIT  NULL  DEFAULT ((0))  

-- 只租不售
ALTER TABLE [dbo].[EST_Estate] ADD IsOnlyRent  BIT NULL DEFAULT ((0))

--官网名称
ALTER TABLE [dbo].[EST_Estate] ADD EstateWebName  NVARCHAR(100) NULL 	

-- 禁止放盘
ALTER TABLE [dbo].[EST_Estate] ADD NoPublic  BIT NULL DEFAULT ((0))



-- 学校表增加字段
--招生电话
ALTER TABLE [dbo].[EDU_School] ADD EnrollmentTel   [nvarchar](20)	NULL 	

--排序分
ALTER TABLE [dbo].[EDU_School] ADD [Sequence]  INT  NULL  DEFAULT ((0))  

--推荐标签
ALTER TABLE [dbo].[EDU_School] ADD RecommendLabel    [nvarchar](100)	NULL 

--交通情况
ALTER TABLE [dbo].[EDU_School] ADD TrafficInfo    [nvarchar](500)	NULL 

--所获奖项
ALTER TABLE [dbo].[EDU_School] ADD AwardsInfo    [nvarchar](500)	NULL 

--硬件设施
ALTER TABLE [dbo].[EDU_School] ADD FacilitiesInfo    [nvarchar](500)	NULL 	

--校长介绍
ALTER TABLE [dbo].[EDU_School] ADD HeadMasterInfo    [nvarchar](500)	NULL 	

--师资力量
ALTER TABLE [dbo].[EDU_School] ADD TeachersInfo    [nvarchar](500)	NULL 

--特色标签
ALTER TABLE [dbo].[EDU_School] ADD FeatureLabel    [nvarchar](100) NULL 


--入学年份
ALTER TABLE [dbo].[EDU_School] ADD EnrollmentYear     [date]  NULL  

--入学积分
ALTER TABLE [dbo].[EDU_School] ADD EnrollmentScore    [decimal](18, 2) NULL  DEFAULT ((0))

--楼盘 开发商名称其他
ALTER TABLE [dbo].[EST_Estate] ADD DeveloperOther  NVARCHAR(100) NULL 

--栋座 楼盘商业类型(1:住宅,2:商业:3写字楼)
ALTER TABLE [dbo].[EST_Building] ADD EstateBusinessType [int] NOT NULL DEFAULT ((0))

--楼层 楼盘商业类型(1:住宅,2:商业:3写字楼)
ALTER TABLE [dbo].[EST_BuildingFloor] ADD EstateBusinessType [int] NOT NULL DEFAULT ((0))


-- 楼盘户型图数量
ALTER TABLE [dbo].[Est_EstateStatistics] ADD HouseTypeImgNum [int] NOT NULL DEFAULT ((0))
--大楼盘子盘数量
ALTER TABLE [dbo].[Est_EstateStatistics] ADD EstateNum [int] NOT NULL DEFAULT ((0))


CREATE TABLE [dbo].[EST_EstateFile](
    [EstateFileID] [bigint] IDENTITY(1,1) NOT NULL,
    [EstateID] [int] NULL,
    [FilePath] [varchar](300) NULL,
    [FileTitle] [nvarchar](50) NULL,
    [FileDesc] [nvarchar](50) NULL,
    [IsDefault] [bit] NULL,
    [Sequence] [int] NULL,
    [IsDelete] [bit] NULL,
    [CreateUserNo] [varchar](50) NULL,
    [CreateUserName] [nvarchar](50) NULL,
    [CreateTime] [datetime] NULL,
    [UpdateUserNo] [varchar](50) NULL,
    [UpdateUserName] [nvarchar](50) NULL,
    [UpdateTime] [datetime] NULL,
    CONSTRAINT [PK_EST_EstateFile] PRIMARY KEY CLUSTERED
(
[EstateFileID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
    ) ON [PRIMARY]

    GO

    SET ANSI_PADDING OFF
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'文件ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'EstateFileID'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼盘ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'EstateID'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'文件地址' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'FilePath'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'文件名称' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'FileTitle'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'文件描述' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'FileDesc'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'是否默认' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'IsDefault'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'排序' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'Sequence'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'是否删除' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'IsDelete'
    GO


--初始化栋座房间数量

UPDATE A
SET A.[RoomNumber]=ISNULL((SELECT SUM(CASE WHEN [IsRecycleBin]=0 AND [IsDelete]=0 THEN 1 ELSE 0 END) AS Num
                           FROM [dbo].[EST_House]
    WHERE BuildingID=A.BuildingID ),0)
    FROM [dbo].[EST_Building] A



修改序列起始值
Seq_EstateImgID

EST_Estate_AdditionInfo
楼盘优势 EstateAdvantage



update [dbo].[CFG_EnumItem]  set ItemNo=20 where ItemName='数据字典参数' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='FunctionModule');
update [dbo].[CFG_EnumItem]  set ItemNo=40 where ItemName='回收站' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='FunctionModule');
update [dbo].[CFG_EnumItem]  set ItemNo=30 where ItemName='导出/入数据' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='FunctionModule');
update [dbo].[CFG_EnumItem]  set ItemNo=10 where ItemName='楼盘管理' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='FunctionModule');
update [dbo].[CFG_EnumItem]  set ItemNo=240	where ItemName='删除房源' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=160	where ItemName='医院' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=180	where ItemName='楼盘基本信息' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=100	where ItemName='学校' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=30	where ItemName='房间' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=170	where ItemName='公园绿地' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=20	where ItemName='栋座单元' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=120	where ItemName='地铁站点' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=110	where ItemName='地铁线路' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=2000	where ItemName='门店' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=50	where ItemName='行政区' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=40	where ItemName='周边设施' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=200	where ItemName='导入清洗数据' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=190	where ItemName='导入楼盘数据' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=90	where ItemName='临近主干道' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=130	where ItemName='地标' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=80	where ItemName='商圈' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=70	where ItemName='板块' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=220	where ItemName='恢复房源' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=150	where ItemName='大楼盘' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=140	where ItemName='环路' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=210	where ItemName='导出清洗数据' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=60	where ItemName='地理片区' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=10	where ItemName='楼盘' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');
update [dbo].[CFG_EnumItem]  set ItemNo=260	where ItemName='楼书' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionItem');


update [dbo].[CFG_EnumItem]  set ItemNo=90	where ItemName='导入' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=60	where ItemName='锁定' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=100	where ItemName='导出' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=50	where ItemName='合并' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=110	where ItemName='恢复' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=30	where ItemName='删除' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=10	where ItemName='新增' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=70	where ItemName='解锁' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=80	where ItemName='设置' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=20	where ItemName='变更' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=40	where ItemName='转移' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=120	where ItemName='取消关联' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=130	where ItemName='关联户型图' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');
update [dbo].[CFG_EnumItem]  set ItemNo=140	where ItemName='编辑' and EnumID in (select  EnumID from [dbo].[CFG_Enum]  where enumname='OpertionType');