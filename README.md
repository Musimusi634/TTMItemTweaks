# TTM Item Tweaks
[The Trial Monolith](https://github.com/kosianodanngoo/TheTrialMonolith/) で追加されるアイテムのバランスを調整するmodです。  

変更点は以下の通りです。
- Dimensional Teleporterを無効化します。  
アイテムの作成や位置の追加などはできますが、テレポートは出来なくなります。  
- High Dimensional Barrierを弱体化します。  
ダメージの無効化は機能しますが、isPickable()の置き換えとインタラクト及び攻撃のキャンセルは無効化されます。  
- Over Clockerを弱体化します。  
攻撃速度の無視やイベントキャンセルの無効化は機能しますが、アイテムクールタイムの無効化はされなくなります。  

これらの機能は`config\ttm_item_tweaks-early.toml`で設定可能です。  
動作には[The Trial Monolith](https://github.com/kosianodanngoo/TheTrialMonolith/) が必要です。