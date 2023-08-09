USE [HDC_MAX]
GO

/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_Street]    Script Date: 2023/8/9 16:42:06 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO



ALTER PROC [dbo].[SP_HDC_EDIT_Street]
@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除
@StreetIDs [dbo].[TYPE_TABLE_intID] READONLY, 
@CityID INT=NULL, 
@DistrictID INT=NULL, 
@StreetName nvarchar(200)=NULL, 
@StreetNameFullPY nvarchar (300)=NULL, 
@Sequence int=NULL, 
@MapPoints NVARCHAR(max)=NULL, 
@IsDelete  bit=NULL, 
@CreateUserNo varchar (50)=NULL, 
@CreateUserName nvarchar (50)=NULL, 
@UpdateUserNo varchar (50)=NULL, 
@UpdateUserName nvarchar (50)=NULL

AS
BEGIN
	IF @OperationType='ADD'  --新增
	BEGIN
		BEGIN TRAN
			INSERT INTO [dbo].[GEO_Street]
			(CityID,DistrictID, StreetName, StreetNameFullPY, Sequence,MapPoints, IsDelete, CreateUserNo, CreateUserName, CreateTime, 
			UpdateUserNo, UpdateUserName, UpdateTime)
			VALUES
			(
			@CityID,@DistrictID, @StreetName, [dbo].[F_GetFullPY](@StreetName), @Sequence,@MapPoints, @IsDelete, @CreateUserNo, @CreateUserName,GETDATE(), 
			@UpdateUserNo, @UpdateUserName,  GETDATE()
			) 
			 
		COMMIT TRAN

	END

	IF @OperationType='UPDATE' AND (SELECT COUNT(*) FROM @StreetIDs)=1 --修改
	BEGIN
		BEGIN TRAN
			UPDATE A
			SET 
			CityID=@CityID,
			DistrictID=@DistrictID,
			StreetName=@StreetName,
			StreetNameFullPY=[dbo].[F_GetFullPY](@StreetName),
			Sequence=@Sequence,
			MapPoints=@MapPoints,
			IsDelete=@IsDelete,
			UpdateUserNo=@UpdateUserNo,
			UpdateUserName=@UpdateUserName, 
			UpdateTime=  GETDATE()
			FROM 
			[dbo].[GEO_Street] A
			JOIN @StreetIDs B ON A.StreetID=B.ID

		COMMIT TRAN

	END

	IF @OperationType='DELETE' AND (SELECT COUNT(*) FROM @StreetIDs)>0 --删除
	BEGIN
		BEGIN TRAN
			UPDATE A
			SET 
			[IsDelete]=1,
			UpdateTime=GETDATE()
			FROM 
			[dbo].[GEO_Street] A
			JOIN @StreetIDs B
			ON A.StreetID=B.ID			

		COMMIT TRAN
	END
END


GO


