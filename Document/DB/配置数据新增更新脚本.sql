UPDATE [dbo].[CFG_EnumItem] SET ItemName='住宅片区' WHERE ItemName='地理片区';
UPDATE [dbo].[CFG_EnumItem] SET ItemName='住宅战区' WHERE ItemName='官网行政区';

INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(12,'写字楼战区',280,1,0,GETDATE());
INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(12,'写字楼片区',290,1,0,GETDATE());
INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(12,'工商铺战区',300,1,0,GETDATE());
INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(12,'工商铺片区',310,1,0,GETDATE());

INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(11,'大盘管理',60,6,0,GETDATE());