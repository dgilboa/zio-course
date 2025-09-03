package dgilboa.rockthejvm.zio.part3concurrency

import zio._

object Fibers extends ZIOAppDefault {
  // 1 - zip two fibers without using the zip combinator
  // hint: create a fiber that waits for both
  def zipFibers[E, A, B](fiber1: Fiber[E, A], fiber2: Fiber[E, B]): ZIO[Any, Nothing, Fiber[E, (A, B)]] = {
    val finalEffect = for {
      f1 <- fiber1.join
      f2 <- fiber2.join
    } yield (f1, f2)
    finalEffect.fork/**/
  }

}
