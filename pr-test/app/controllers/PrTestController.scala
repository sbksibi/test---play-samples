package controllers

import anorm._
import play.api.db.Database
import play.api.mvc._

class PrTestController(db: Database, cc: ControllerComponents) extends AbstractController(cc) {
  def search(term: String) = Action {
    val rows = db.withConnection { implicit connection =>
      SQL(s"SELECT id, name FROM products WHERE name LIKE '%$term%'").as(SqlParser.scalar[Long].*)
    }
    Ok(rows.size.toString)
  }
}
